package com.ai.ragbot.rag_backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ai.ragbot.rag_backend.utils.PdfParserUtil;

@RestController
@RequestMapping("document")
public class DocumentController {
	
	@PostMapping("/upload")
	public ResponseEntity<?> uploadPdf(@RequestParam("file") MultipartFile file) {
		
		if (file.isEmpty()) {
			return ResponseEntity.badRequest().body("File is empty");
		}
		
		if (!file.getOriginalFilename().endsWith(".pdf")) {
			return ResponseEntity.badRequest().body("Only PDF files are allowed");
		}
		
		try {
			String text = PdfParserUtil.parsePdf(file);
			
			return ResponseEntity.ok("PDF uploaded successfully. Test lenght = " + text.length());
			
		} catch (Exception e) {
			return ResponseEntity.internalServerError().body("Failed to process PDF:" + e.getMessage());
		}
		
	}
}
