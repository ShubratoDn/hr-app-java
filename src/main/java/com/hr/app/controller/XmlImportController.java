package com.hr.app.controller;

import com.hr.app.entity.Employee;
import com.hr.app.service.XmlImportService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.MediaType;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/api/import", produces = MediaType.APPLICATION_JSON_VALUE)
@CrossOrigin(origins = "*") // Allow CORS for Angular frontend
public class XmlImportController {

    private static final Logger log = LoggerFactory.getLogger(XmlImportController.class);

    private final XmlImportService xmlImportService;
    
    public XmlImportController(XmlImportService xmlImportService) {
        this.xmlImportService = xmlImportService;
    }
    
    /**
     * Import employees from XML file upload
     * POST /api/import/xml
     */
    @PostMapping("/xml")
    public ResponseEntity<Map<String, Object>> importEmployeesFromXmlFile(@RequestParam("file") MultipartFile file) {
        log.info("REST request to import employees from XML file: {}", file.getOriginalFilename());
        
        try {
            // Validate file
            if (file.isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(createErrorResponse("File is empty"));
            }
            
            if (!file.getOriginalFilename().toLowerCase().endsWith(".xml")) {
                return ResponseEntity.badRequest()
                    .body(createErrorResponse("File must be an XML file"));
            }
            
            // Import employees
            List<Employee> importedEmployees = xmlImportService.importEmployeesFromXml(file);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "XML import completed successfully");
            response.put("importedCount", importedEmployees.size());
            response.put("employees", importedEmployees);
            
            return ResponseEntity.ok(response);
            
        } catch (IOException e) {
            log.error("Error reading XML file: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(createErrorResponse("Error reading XML file: " + e.getMessage()));
        } catch (Exception e) {
            log.error("Error importing XML file: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(createErrorResponse("Error importing XML file: " + e.getMessage()));
        }
    }
    
    /**
     * Import employees from XML string content
     * POST /api/import/xml/string
     */
    @PostMapping("/xml/string")
    public ResponseEntity<Map<String, Object>> importEmployeesFromXmlString(@RequestBody String xmlContent) {
        log.info("REST request to import employees from XML string content");
        
        try {
            // Import employees
            List<Employee> importedEmployees = xmlImportService.importEmployeesFromXmlString(xmlContent);
            
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "XML import completed successfully");
            response.put("importedCount", importedEmployees.size());
            response.put("employees", importedEmployees);
            
            return ResponseEntity.ok(response);
            
        } catch (IOException e) {
            log.error("Error parsing XML content: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(createErrorResponse("Error parsing XML content: " + e.getMessage()));
        } catch (Exception e) {
            log.error("Error importing XML content: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(createErrorResponse("Error importing XML content: " + e.getMessage()));
        }
    }
    
    /**
     * Create error response
     */
    private Map<String, Object> createErrorResponse(String message) {
        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("message", message);
        response.put("importedCount", 0);
        return response;
    }
}
