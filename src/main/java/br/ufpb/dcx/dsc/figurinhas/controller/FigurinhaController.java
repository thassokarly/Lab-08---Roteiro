package br.ufpb.dcx.dsc.figurinhas.controller;

import br.ufpb.dcx.dsc.figurinhas.dto.FigurinhaDTO;
import br.ufpb.dcx.dsc.figurinhas.models.Figurinha;
import br.ufpb.dcx.dsc.figurinhas.services.FigurinhaService;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(path="/api")
public class FigurinhaController {

    private final ModelMapper modelMapper;
    private final FigurinhaService figurinhaService;

    public FigurinhaController(FigurinhaService figurinhaService, ModelMapper modelMapper) {
        this.figurinhaService = figurinhaService;
        this.modelMapper = modelMapper;
    }

    @GetMapping(path = "/figurinha/{figurinhaId}")
    public FigurinhaDTO getFigurinha(@PathVariable Long figurinhaId){
        Figurinha figurinha =  figurinhaService.getFigurinha(figurinhaId);
        return convertToDTO(figurinha);
    }

    @GetMapping("/figurinha")
    public List<FigurinhaDTO> getFilteredFigurinhas(){
        List<Figurinha> figurinhas = figurinhaService.listFigurinhas();
        return figurinhas.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @PostMapping("/figurinha")
    @ResponseStatus(HttpStatus.CREATED)
    public FigurinhaDTO createFigurinha(@Valid @RequestBody FigurinhaDTO figurinhaDTO){
        Figurinha figurinha = convertToEntity(figurinhaDTO);
        Figurinha figurinhaCriada = figurinhaService.saveFigurinha(figurinha);
        return convertToDTO(figurinhaCriada);
    }

    @PutMapping("/figurinha/{figurinhaId}")
    public FigurinhaDTO updateFigurinha(@PathVariable Long figurinhaId, @Valid @RequestBody FigurinhaDTO figurinhaDTO){
        Figurinha figurinha = convertToEntity(figurinhaDTO);
        Figurinha figurinhaAtualizada = figurinhaService.updateFigurinha(figurinhaId, figurinha);
        return convertToDTO(figurinhaAtualizada);
    }

    @DeleteMapping("/figurinha/{figurinhaId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFigurinha(@PathVariable Long figurinhaId){
        figurinhaService.deleteFigurinha(figurinhaId);
    }

    private FigurinhaDTO convertToDTO(Figurinha figurinha) {
        return modelMapper.map(figurinha, FigurinhaDTO.class);
    }

    private Figurinha convertToEntity(FigurinhaDTO figurinhaDTO) {
        return modelMapper.map(figurinhaDTO, Figurinha.class);
    }
}