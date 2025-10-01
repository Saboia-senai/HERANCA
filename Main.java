package heranca;

public class Main {
	    public static void main(String[] args) {
	        PessoaFisica pf = new PessoaFisica("João", "99999-9999", "123.456.789-00", "MG-12.345.678");
	        PessoaJuridica pj = new PessoaJuridica("apple", "3333-3333", "12.345.678/0001-99");

	        System.out.println("Pessoa Física:");
	        System.out.println("Nome: " + pf.getNome());
	        System.out.println("Telefone: " + pf.getTelefone());
	        System.out.println("CPF: " + pf.getCpf());
	        System.out.println("RG: " + pf.getRg());

	        System.out.println("\nPessoa Jurídica:");
	        System.out.println("Nome: " + pj.getNome());
	        System.out.println("Telefone: " + pj.getTelefone());
	        System.out.println("CNPJ: " + pj.getCnpj());
	    }
	}


