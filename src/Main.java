import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== UC1: Coleta e Envio de Amostra (Folha) ===");
        System.out.print("Código da amostra: ");
        int codigo = Integer.parseInt(sc.nextLine());

        System.out.print("Tipo de diagnóstico: ");
        String diagnostico = sc.nextLine();

        System.out.print("Município de coleta: ");
        String municipio = sc.nextLine();

        System.out.print("Responsável pela coleta: ");
        String coletor = sc.nextLine();

        System.out.print("Coordenadas: ");
        String coordenadas = sc.nextLine();

        System.out.print("Destinação final prevista: ");
        String destinacao = sc.nextLine();

        System.out.print("Área foliar (cm²): ");
        double areaFoliar = Double.parseDouble(sc.nextLine().replace(",", "."));

        System.out.print("Estágio de maturação: ");
        String maturacao = sc.nextLine();

        AmostraFolha amostra = new AmostraFolha(
            codigo, diagnostico, municipio, coletor, coordenadas, destinacao, areaFoliar, maturacao
        );

        System.out.println("\n=== UC2: Recebimento no Laboratório ===");
        System.out.print("Nome do analista: ");
        String analista = sc.nextLine();
        amostra.receber(analista);

        System.out.println("\n=== UC3: Processamento ===");
        System.out.print("Data início: ");
        String dataIniProc = sc.nextLine();
        System.out.print("Data fim: ");
        String dataFimProc = sc.nextLine();
        System.out.print("Método de processamento: ");
        String metodo = sc.nextLine();
        System.out.print("Temperatura (°C): ");
        double temp = Double.parseDouble(sc.nextLine().replace(",", "."));

        Processamento proc = new Processamento(dataIniProc, dataFimProc, analista, amostra, metodo, temp);
        amostra.registrarProcessamento(proc);

        System.out.println("\n=== UC4: Extração ===");
        System.out.print("Solvente utilizado: ");
        String solvente = sc.nextLine();
        System.out.print("Rendimento (%): ");
        double rendimento = Double.parseDouble(sc.nextLine().replace(",", "."));

        Extracao ext = new Extracao(dataIniProc, dataFimProc, analista, amostra, solvente, rendimento);
        amostra.registrarExtracao(ext);

        System.out.println("\n=== UC5: Determinação ===");
        System.out.print("Composto alvo: ");
        String composto = sc.nextLine();
        System.out.print("Resultado encontrado: ");
        String resultado = sc.nextLine();

        Determinacao det = new Determinacao(dataIniProc, dataFimProc, analista, amostra, composto, resultado);
        amostra.registrarDeterminacao(det);

        System.out.println("\n=== UC6: Relatório Final ===");
        System.out.println(amostra.gerarRelatorio());

        sc.close();
    }
}
