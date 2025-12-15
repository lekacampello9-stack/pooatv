public class Cliente {
    private String cpf;
    private String nome;
    private String telefone;
    private String email;

    // Construtor
    public Cliente(String cpf, String nome, String telefone, String email) {
        setCpf(cpf);
        setNome(nome);
        setTelefone(telefone);
        setEmail(email);
    }

    // Getters e Setters com validação
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        if (cpf == null || cpf.isEmpty()) {
            System.out.println("CPF não pode ser vazio.");
            return;
        }
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isEmpty()) {
            System.out.println("Nome inválido.");
            return;
        }
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        if (telefone == null || telefone.isEmpty()) {
            System.out.println("Telefone não pode ser vazio.");
            return;
        }
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
