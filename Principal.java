package heranca;

public class Principal {

	public static void main(String[] args) {

		Pessoa pessoa = new Pessoa("João da Silva", "(11) 99999-9999");

		System.out.println("Pessoa: ");
		System.out.println("Nome: " + pessoa.getNome());
		System.out.println("Telefone" + pessoa.getTelefone());

		PessoaFisica pessoaFisica = new PessoaFisica("João da Silva", "(11)77777-7777", "47442907873", "596256845544");
		System.out.println("Pessoa: ");
		System.out.println("Nome: " + pessoaFisica.getNome());
		System.out.println("Telefone: " + pessoaFisica.getTelefone());
		System.out.println("Cpf: " + pessoaFisica.getCpf());
		System.out.println("Rg: " + pessoaFisica.getRg());

		PessoaJuridica pessoaJuridica = new PessoaJuridica("Empresa void", "(11)99888-9595", "48541558425");
		System.out.println("Pessoa: ");
		System.out.println("Nome: " + pessoaJuridica.getNome());
		System.out.println("Telefone: " + pessoaJuridica.getTelefone());
		System.out.println("Cnpj: " + pessoaJuridica.getCnpj());
	}
}
