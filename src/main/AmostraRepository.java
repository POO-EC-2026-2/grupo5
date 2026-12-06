import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AmostraRepository {

    private final List<Amostra> amostras = new ArrayList<>();

    // salvar amostra
    public void salvar(Amostra amostra) {
        if (amostra == null) {
            throw new IllegalArgumentException("A amostra não pode ser nula.");
        }
        if (buscarPorCodigo(amostra.getCodigoAmostra()).isPresent()) {
            throw new IllegalArgumentException(
                "Já existe uma amostra com o código " + amostra.getCodigoAmostra());
        }
        amostras.add(amostra);
    }

    // busca no codigo e se não achar retorna null
    public Optional<Amostra> buscarPorCodigo(int codigo) {
        for (Amostra a : amostras) {
            if (a.getCodigoAmostra() == codigo) {
                return Optional.of(a);
            }
        }
        return Optional.empty();
    }

    // Devolve todas as amostras (uma cópia, para proteger a lista interna).
    public List<Amostra> listarTodas() {
        return new ArrayList<>(amostras);
    }

    // lista de amostras 
    public List<Amostra> listarPorMunicipio(String municipio) {
        List<Amostra> resultado = new ArrayList<>();
        for (Amostra a : amostras) {
            if (a.getMunicipioColeta().equalsIgnoreCase(municipio)) {
                resultado.add(a);
            }
        }
        return resultado;
    }

    // remove amostra
    public boolean remover(int codigo) {
        return amostras.removeIf(a -> a.getCodigoAmostra() == codigo);
    }

    public int quantidade() {
        return amostras.size();
    }
}