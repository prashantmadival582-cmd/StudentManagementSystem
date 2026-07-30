package com.google.StudentManagementSystem.controller;

import java.io.ByteArrayOutputStream;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.google.StudentManagementSystem.entity.Student;
import com.google.StudentManagementSystem.service.StudentService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfWriter;
import com.lowagie.text.Document;


import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.data.domain.Page;



@Controller
public class StudentController {

	@Autowired
	private StudentService studentService;

	@GetMapping("/student/register")
	public String registerPage() {
		return "student";
	}

	@PostMapping("/student/save")
	public String saveStudent(@ModelAttribute Student student) {

		studentService.saveStudent(student);

		return "redirect:/students";
	}
	//view students
	@GetMapping("/students")
	public String viewStudents(
	        @RequestParam(defaultValue = "0") int page,
	        @RequestParam(defaultValue = "5") int size,
	        Model model) {

	    Page<Student> studentPage =
	            studentService.getStudentsByPage(page, size);

	    model.addAttribute("students", studentPage.getContent());

	    model.addAttribute("currentPage", page);

	    model.addAttribute("totalPages", studentPage.getTotalPages());

	    model.addAttribute("pageSize", size);

	    return "viewstudents";
	}
	
	
	@GetMapping("/student/delete/{id}")
	public String deleteStudent(@PathVariable Long id) {

	    studentService.deleteStudent(id);

	    return "redirect:/students";
	}
	
	@GetMapping("/student/edit/{id}")
	public String editStudent(@PathVariable Long id,
	                          Model model) {

	    model.addAttribute("student",
	            studentService.getStudentById(id));

	    return "editstudent";
	}
	
	@PostMapping("/student/update")
	public String updateStudent(@ModelAttribute Student student) {

	    studentService.updateStudent(student);

	    return "redirect:/students";

	}
	//student login
	@PostMapping("/student/login")
	public String studentLogin(@RequestParam String email,
	                           @RequestParam String password,
	                           Model model) {

	    Student student = studentService.login(email, password);

	    if(student != null){

	        model.addAttribute("student", student);

	        return "studenthome";
	    }

	    return "studentlogin";
	}
	
	
	//payment status
	@PostMapping("/student/payment/update")
	public String updatePaymentStatus(@RequestParam Long id,
	                                  @RequestParam String paymentStatus) {

	    Student student = studentService.getStudentById(id);

	    if (student != null) {

	        student.setPaymentStatus(paymentStatus);

	        studentService.updateStudent(student);
	    }

	    return "redirect:/students";
	}
	
	//
	@GetMapping("/student/payment/{id}")
	public String paymentPage(@PathVariable Long id, Model model) {

	    Student student = studentService.getStudentById(id);

	    model.addAttribute("student", student);

	    return "paymentstatus";
	}
	
	
	//download pdf
	@GetMapping("/student/download/pdf/{id}")
	public ResponseEntity<byte[]> downloadStudentPdf(@PathVariable Long id) {

	    Student student = studentService.getStudentById(id);

	    if (student == null) {
	        return ResponseEntity.notFound().build();
	    }

	    try {

	        ByteArrayOutputStream outputStream =
	                new ByteArrayOutputStream();

	        Document document = new Document() ;

	        PdfWriter.getInstance(document, outputStream);

	        document.open();

	        document.add(new Paragraph("STUDENT DETAILS"));
	        document.add(new Paragraph("--------------------------------"));

	        document.add(new Paragraph("Name: "
	                + student.getName()));

	        document.add(new Paragraph("Email: "
	                + student.getEmail()));

	        document.add(new Paragraph("Date of Birth: "
	                + student.getDob()));

	        document.add(new Paragraph("Gender: "
	                + student.getGender()));

	        document.add(new Paragraph("Place: "
	                + student.getPlace()));

	        document.add(new Paragraph("Phone: "
	                + student.getPhone()));

	        document.add(new Paragraph("Fees: "
	                + student.getFees()));
	        
	        document.add(new Paragraph("Payment Status: "
	                + student.getPaymentStatus()));

	        document.close();

	        return ResponseEntity.ok()
	                .header(HttpHeaders.CONTENT_DISPOSITION,
	                        "attachment; filename=student_" + student.getId() + ".pdf")
	                .contentType(MediaType.APPLICATION_PDF)
	                .body(outputStream.toByteArray());

	    } catch (Exception e) {

	        e.printStackTrace();

	        return ResponseEntity.internalServerError().build();
	    }
	}
	
	///xl download
	/// 
	// ================================
	// DOWNLOAD STUDENT EXCEL
	// ================================

	@GetMapping("/student/download/excel/{id}")
	public ResponseEntity<byte[]> downloadStudentExcel(
	        @PathVariable Long id) {

	    // Get student from database
	    Student student = studentService.getStudentById(id);

	    // Check student exists or not
	    if (student == null) {

	        return ResponseEntity.notFound().build();
	    }

	    try {

	        // Create Excel workbook
	        Workbook workbook = new XSSFWorkbook();

	        // Create Excel sheet
	        Sheet sheet = workbook.createSheet("Student Details");


	        // Create header row
	        Row headerRow = sheet.createRow(0);

	        headerRow.createCell(0)
	                .setCellValue("Field");

	        headerRow.createCell(1)
	                .setCellValue("Value");


	        // Name
	        Row row1 = sheet.createRow(1);

	        row1.createCell(0)
	                .setCellValue("Name");

	        row1.createCell(1)
	                .setCellValue(student.getName());


	        // Email
	        Row row2 = sheet.createRow(2);

	        row2.createCell(0)
	                .setCellValue("Email");

	        row2.createCell(1)
	                .setCellValue(student.getEmail());


	        // Date of Birth
	        Row row3 = sheet.createRow(3);

	        row3.createCell(0)
	                .setCellValue("Date of Birth");

	        row3.createCell(1)
	                .setCellValue(
	                        String.valueOf(student.getDob())
	                );


	        // Gender
	        Row row4 = sheet.createRow(4);

	        row4.createCell(0)
	                .setCellValue("Gender");

	        row4.createCell(1)
	                .setCellValue(student.getGender());


	        // Place
	        Row row5 = sheet.createRow(5);

	        row5.createCell(0)
	                .setCellValue("Place");

	        row5.createCell(1)
	                .setCellValue(student.getPlace());


	        // Phone
	        Row row6 = sheet.createRow(6);

	        row6.createCell(0)
	                .setCellValue("Phone");

	        row6.createCell(1)
	                .setCellValue(
	                        String.valueOf(student.getPhone())
	                );


	        // Fees
	        Row row7 = sheet.createRow(7);

	        row7.createCell(0)
	                .setCellValue("Fees");

	        row7.createCell(1)
	                .setCellValue(
	                        String.valueOf(student.getFees())
	                );
	        
	     // Payment Status
	        Row row8 = sheet.createRow(8);

	        row8.createCell(0)
	                .setCellValue("Payment Status");

	        row8.createCell(1)
	                .setCellValue(student.getPaymentStatus());


	        // Automatically adjust column width
	        sheet.autoSizeColumn(0);
	        sheet.autoSizeColumn(1);


	        // Create output stream
	        ByteArrayOutputStream outputStream =
	                new ByteArrayOutputStream();


	        // Write workbook to output stream
	        workbook.write(outputStream);


	        // Close workbook
	        workbook.close();


	        // Return Excel file to browser
	        return ResponseEntity.ok()

	                .header(
	                        HttpHeaders.CONTENT_DISPOSITION,
	                        "attachment; filename=student_"
	                                + student.getId()
	                                + ".xlsx"
	                )

	                .contentType(
	                        MediaType.parseMediaType(
	                                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
	                        )
	                )

	                .body(
	                        outputStream.toByteArray()
	                );


	    } catch (Exception e) {

	        e.printStackTrace();

	        return ResponseEntity
	                .internalServerError()
	                .build();
	    }
	}
}
