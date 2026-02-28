package com.example.demo.mapper;

import com.example.demo.dto.request.SheetRequest;
import com.example.demo.dto.response.SheetResponse;
import com.example.demo.entity.Sheet;

public class SheetMapper {

    public static Sheet toEntity(SheetRequest request) {
        Sheet sheet = new Sheet();
        sheet.setSheetName(request.getName());
        sheet.setDescription(request.getDescription());
        return sheet;
    }

    public static SheetResponse toResponse(Sheet sheet) {
        SheetResponse response = new SheetResponse();
        response.setId(sheet.getSheetId());
        response.setName(sheet.getSheetName());
        response.setDescription(sheet.getDescription());
        response.setCreatedAt(sheet.getCreatedAt());
        response.setProblemCount(sheet.getSheetProblems() != null ? sheet.getSheetProblems().size() : 0);
        return response;
    }

    public static void updateEntity(Sheet sheet, SheetRequest request) {
        sheet.setSheetName(request.getName());
        sheet.setDescription(request.getDescription());
    }
}