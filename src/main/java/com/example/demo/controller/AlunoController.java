package com.example.demo.controller;

import com.example.demo.dto.AlunoRequestDto;
import com.example.demo.dto.AlunoResponseDto;
import com.example.demo.service.AlunoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alunos")
public class AlunoController {
    private final AlunoService alunoService;

    public AlunoController(AlunoService alunoService) {
        this.alunoService = alunoService;
    }

    @GetMapping
    public List<AlunoResponseDto> listar(){
        return alunoService.getAllAlunos();
    }

    @PostMapping
    public AlunoResponseDto criar(@RequestBody AlunoRequestDto dto) {
        return alunoService.criarAluno(dto);
    }
}
