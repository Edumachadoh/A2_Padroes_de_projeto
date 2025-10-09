public interface IPagamento {
    // a interface ITransporte tem o método processar() do tipo void que retorna uma mensagem dizendo o valor processado
    // processar recebe como parâmetro somente o valor em formato double a ser processado, poderia receber também cpf, email, enderaço, etc, mas eu optei somente pelo valor
    void processar(double valor);
}
