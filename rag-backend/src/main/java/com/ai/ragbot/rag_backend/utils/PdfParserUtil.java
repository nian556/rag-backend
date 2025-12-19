package com.ai.ragbot.rag_backend.utils;

import java.io.InputStream;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.web.multipart.MultipartFile;

public class PdfParserUtil {
	
	public static String  parsePdf(MultipartFile file) throws Exception{
		
		try (InputStream inputStream = file.getInputStream();
				PDDocument document = PDDocument.load(inputStream)){
			PDFTextStripper stripper = new PDFTextStripper();
			stripper.setSortByPosition(true);
			
			return stripper.getText(document);
			
		}
	}
}
