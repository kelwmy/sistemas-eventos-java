public class Event {

    String nome;
    String endereco;
    String categoria;
    String horario;
    String descricao;

    public Event(String nome, String endereco, String categoria, String horario, String descricao) {
        this.nome = nome;
        this.endereco = endereco;
        this.categoria = categoria;
        this.horario = horario;
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return "Nome: " + nome +
               " | Endereço: " + endereco +
               " | Categoria: " + categoria +
               " | Horário: " + horario +
               " | Descrição: " + descricao;
    }
}