package br.ufpb.dcx.dsc.figurinhas.services;

import br.ufpb.dcx.dsc.figurinhas.exception.ResourceNotFoundException;
import br.ufpb.dcx.dsc.figurinhas.models.Figurinha;
import br.ufpb.dcx.dsc.figurinhas.repository.FigurinhaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FigurinhaService {

    private final FigurinhaRepository figurinhaRepository;

    public FigurinhaService(FigurinhaRepository figurinhaRepository){
        this.figurinhaRepository = figurinhaRepository;
    }

    public Figurinha getFigurinha(Long id){
        return figurinhaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Figurinha não encontrada com id: " + id));
    }

    public List<Figurinha> listFigurinhas() {
        return figurinhaRepository.findAll();
    }

    public Figurinha saveFigurinha(Figurinha f) {
        return figurinhaRepository.save(f);
    }

    public void deleteFigurinha(Long id) {
        if (!figurinhaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Figurinha não encontrada com id: " + id);
        }
        figurinhaRepository.deleteById(id);
    }

    public Figurinha updateFigurinha(Long id, Figurinha f) {
        Figurinha toUpdate = figurinhaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Figurinha não encontrada com id: " + id));

        toUpdate.setSelecao(f.getSelecao());
        toUpdate.setNome(f.getNome());

        return figurinhaRepository.save(toUpdate);
    }
}