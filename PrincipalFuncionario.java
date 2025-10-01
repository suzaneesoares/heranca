package heranca;

public class PrincipalFuncionario {

	public static void main(String[] args) {
		Funcionario funcionario = new Funcionario("Maria", "47089092-23", 1800, "secretaria", "financeiro");
		System.out.println("Funcionario");
		System.out.println("Nome: " + funcionario.getNome());
		System.out.println("CPF: " + funcionario.getCpf());
		System.out.println("Salário: " + funcionario.getSalario());
		System.out.println("Cargo: " + funcionario.getCargo());
		System.out.println("Departamento: " + funcionario.getDepartamento());
		System.out.println("--------------------------------------------");

		Atendente atendente = new Atendente("Suzane", "40289092-54", 1500, "atendente", "comercial", 500);
		System.out.println("Atendente");
		System.out.println("Nome: " + atendente.getNome());
		System.out.println("CPF: " + atendente.getCpf());
		System.out.println("Salário: " + atendente.getSalario());
		System.out.println("Cargo: " + atendente.getCargo());
		System.out.println("Departamento: " + atendente.getDepartamento());
		System.out.println("Ajuda de custo: " + atendente.getAjudadeCusto());
		System.out.println("--------------------------------------------");

		Gerente gerente = new Gerente("Felipe", "408763092-35", 2000, "gerente", "comercial", "vale refeição", 650);
		System.out.println("Gerente");
		System.out.println("Nome: " + gerente.getNome());
		System.out.println("CPF: " + gerente.getCpf());
		System.out.println("Salário: " + gerente.getSalario());
		System.out.println("Cargo: " + gerente.getCargo());
		System.out.println("Departamento: " + gerente.getCargo());
		System.out.println("Benefícios: " + gerente.getBeneficios());
		System.out.println("Premiação: " + gerente.getPremiacao());
	}
}