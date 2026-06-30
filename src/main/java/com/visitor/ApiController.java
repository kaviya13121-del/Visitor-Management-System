package com.visitor;

import java.util.List;


import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.io.File;
import java.io.IOException;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.FileSystems;
import java.nio.file.Path;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;

import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "http://127.0.0.1:5500")
@RestController
@RequestMapping("/api")
public class ApiController {

    @Autowired
    private VisitorRepository visitorRepository;

    @PostMapping("/register")
    public Visitor register(@RequestBody Visitor visitor) {
        return visitorRepository.save(visitor);
    }
    @PutMapping("/updatefiles/{email}")
    public Visitor updateFiles(@PathVariable String email,
                               @RequestBody Visitor updatedVisitor){

        Visitor visitor = visitorRepository.findById(email).orElse(null);

        if(visitor != null){

            visitor.setPhotoPath(updatedVisitor.getPhotoPath());
            visitor.setIdProofPath(updatedVisitor.getIdProofPath());

            return visitorRepository.save(visitor);
        }

        return null;
    }

    @GetMapping("/visitors")
    public List<Visitor> getAllVisitors() {
        return visitorRepository.findAll();
    }
    @PutMapping("/update/{email}")
    public Visitor updateVisitor(@PathVariable String email,
                                 @RequestBody Visitor updatedVisitor) {

        Visitor visitor = visitorRepository.findById(email).orElse(null);

        if (visitor != null) {
            visitor.setFullName(updatedVisitor.getFullName());
            visitor.setMobileNumber(updatedVisitor.getMobileNumber());
            visitor.setCompany(updatedVisitor.getCompany());
            visitor.setPurpose(updatedVisitor.getPurpose());
            visitor.setHostEmployee(updatedVisitor.getHostEmployee());

            return visitorRepository.save(visitor);
        }

        return null;
    }
        @DeleteMapping("/delete/{email}")
        public String deleteVisitor(@PathVariable String email) {

            visitorRepository.deleteById(email);

            return "Visitor Deleted Successfully";
        
    }
        @PostMapping("/login")
        public ResponseEntity<String> login(@RequestBody LoginRequest request) throws Exception {

            Visitor visitor = visitorRepository.findById(request.getEmail()).orElse(null);

            if (visitor == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("Visitor Not Found");
            }

            if (!visitor.getPassword().equals(request.getPassword())) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("Invalid Password");
            }

            try {
                generatePass(visitor.getEmail());
            } catch (Exception e) {
                e.printStackTrace();
            }

            return ResponseEntity.ok("Login Successful");
        }
        @PostMapping("/upload/photo")
        public String uploadPhoto(@RequestParam("file") MultipartFile file)
                throws IOException {

            String uploadDir = "C:/uploads/";

            File directory = new File(uploadDir);

            if (!directory.exists()) {
                directory.mkdirs();
            }

            String filePath = uploadDir + file.getOriginalFilename();

            file.transferTo(new File(filePath));

            return "Photo Uploaded Successfully";
        }
        @PostMapping("/upload/idproof")
        public String uploadIdProof(@RequestParam("file") MultipartFile file)
                throws IOException {

            File folder = new File("C:/uploads");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            String filePath = "C:/uploads/" + file.getOriginalFilename();
            System.out.println(filePath);

            file.transferTo(new File(filePath));

            return "ID Proof Uploaded Successfully";
        }
       
        @GetMapping("/dashboard")
        public Map<String, Object> getDashboard() {

            Map<String, Object> dashboard = new HashMap<>();

            dashboard.put("Visitor Count", visitorRepository.count());
            dashboard.put("Today's Visitors", visitorRepository.count());
            dashboard.put("Pending Approvals", 2);

            return dashboard;
        }
        @GetMapping("/reports")
        public Map<String, Object> getReports() {

            Map<String, Object> report = new HashMap<>();

            report.put("Daily Visitors", visitorRepository.count());
            report.put("Weekly Visitors", visitorRepository.count());
            report.put("Monthly Visitors", visitorRepository.count());

            return report;
        }
        @PostMapping("/generatepass/{email}")
        public String generatePass(@PathVariable String email) throws Exception {

            Visitor visitor = visitorRepository.findById(email).orElse(null);

            if(visitor == null){
                return "Visitor Not Found";
            }

            String qrData =
                    "Visitor Name: " + visitor.getFullName() +
                    "\nEmail: " + visitor.getEmail() +
                    "\nCompany: " + visitor.getCompany() +
                    "\nPurpose: " + visitor.getPurpose() +
                    "\nHost: " + visitor.getHostEmployee();

            File folder = new File("C:/uploads");
            if(!folder.exists()){
                folder.mkdirs();
            }

            String path = "C:/uploads/" + visitor.getEmail() + "_pass.png";

            BitMatrix matrix = new MultiFormatWriter().encode(
                    qrData,
                    BarcodeFormat.QR_CODE,
                    400,
                    400);

            Path pathObject = FileSystems.getDefault().getPath(path);

            MatrixToImageWriter.writeToPath(
                    matrix,
                    "PNG",
                    pathObject);

            return "QR Generated Successfully";
        }
               
}