package aula4.exercicio2;

public abstract class Usuario {
    private String nome;
    private String email;
    private String senha;
    private final boolean administrador;
    private boolean logado;

    protected Usuario(String nome, String email, String senha, boolean administrador) {
        setNome(nome);
        setEmail(email);
        definirSenha(senha);
        this.administrador = administrador;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome não pode ficar vazio.");
        }
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("O e-mail não pode ficar vazio.");
        }
        this.email = email;
    }

    public boolean isAdministrador() {
        return administrador;
    }

    public boolean isLogado() {
        return logado;
    }

    public boolean realizarLogin(String email, String senha) {
        logado = this.email.equals(email) && this.senha.equals(senha);
        return logado;
    }

    public void realizarLogoff() {
        logado = false;
    }

    public void alterarDados(String novoNome, String novoEmail) {
        setNome(novoNome);
        setEmail(novoEmail);
    }

    public boolean alterarSenha(String senhaAtual, String novaSenha) {
        if (!senha.equals(senhaAtual)) {
            return false;
        }
        definirSenha(novaSenha);
        return true;
    }

    private void definirSenha(String senha) {
        if (senha == null || senha.isBlank()) {
            throw new IllegalArgumentException("A senha não pode ficar vazia.");
        }
        this.senha = senha;
    }
}
