/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Conexao;

import java.io.BufferedReader;
import java.sql.PreparedStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;

public class Conexao {

    private Connection c;
    private String banco = "farmacia"; // Nome do banco de dados
    private String usuario = "root";
    private String senha = "";

    private static final String MYSQL_DUMP_PATH = "C:\\xampp\\mysql\\bin\\mysqldump.exe"; // Caminho do mysqldump
    // Obtendo o caminho da pasta de backups na Área de Trabalho
    private static final String pastaPath = "F:\\PROGRAMAS\\arquivo\\APP\\MAYLA" + File.separator + "CACONDA";

    // Formato para nome do arquivo de backup
    private static final String DATA_EXPIRACAO = "C:\\APPFARMACIA\\MYSQL\\ALFREDO\\dataLimite.txt"; // Data de expiração
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy MM dd HH mm");
    private static final String BACKUP_PATH = pastaPath + File.separator + "MERCIANA-" + dateFormat.format(new Date()) + ".sql";

    public void verificarLicenca() {
        try {
            if (verificarTempoRestanteParaExpirar()) {
                // Realizar backup antes da expiração
                fazerBackup();
            } else if (licencaExpirada()) {
                // Se a licença expirou, faça backup e depois apague o banco de dados
                JOptionPane.showMessageDialog(null, "LICENÇA EXPIRADA! CONTACTAR O FORNECEDOR...");
                fazerBackup();  // Backup antes de apagar a base de dados
                apagarBancoDeDados();  // Apagar a base de dados após o backup
            } else {
                System.out.println("Licença ainda válida.");
            }
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    private static boolean verificarTempoRestanteParaExpirar() throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm");

        // Ler a data de expiração do arquivo
        String dataExpiracaoString = lerPrimeiraLinhaDoArquivo(); // Lê a primeira linha, que deve ser a data

        if (dataExpiracaoString == null) {
            System.out.println("Erro ao ler a data de expiração.");
            return false;
        }

        // Imprimir a data lida para verificar se está correta
        System.out.println("Data lida do arquivo: " + dataExpiracaoString);

        // Tentar fazer o parse da data
        Date dataExpiracao = sdf.parse(dataExpiracaoString);
        Date agora = new Date();

        long diferencaMillis = dataExpiracao.getTime() - agora.getTime();
        long minutosRestantes = diferencaMillis / (60 * 1000);

        return minutosRestantes <= 1 && minutosRestantes > 0; // Verifica se falta 1 minuto
    }

    private static String lerPrimeiraLinhaDoArquivo() {
        // Verificar se o arquivo existe
        File arquivo = new File(DATA_EXPIRACAO);
        if (!arquivo.exists()) {
            System.out.println("Arquivo não encontrado: " + DATA_EXPIRACAO);
            return null; // Retorna null se o arquivo não for encontrado
        }

        String primeiraLinha = null;
        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_EXPIRACAO))) {
            primeiraLinha = reader.readLine(); // Lê a primeira linha
        } catch (IOException e) {
            e.printStackTrace();
        }
        return primeiraLinha; // Retorna a primeira linha ou null caso haja erro
    }

    private static boolean licencaExpirada() throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm");

        // Ler a data de expiração do arquivo
        String dataExpiracaoString = lerPrimeiraLinhaDoArquivo(); // Lê a primeira linha

        if (dataExpiracaoString == null) {
            System.out.println("Erro ao ler a data de expiração.");
            return false;
        }

        // Tentar fazer o parse da data
        Date dataExpiracao = sdf.parse(dataExpiracaoString);
        Date agora = new Date();

        return agora.after(dataExpiracao); // Retorna true se a data já passou
    }

    public void fazerBackup() {
        try {
            // Criar a pasta de backup se não existir
            File pasta = new File(pastaPath);
            if (!pasta.exists()) {
                pasta.mkdirs();
            }

            // Formatar corretamente o comando mysqldump
            String comando;
            if (senha.isEmpty()) {
                comando = String.format("\"%s\" -u%s %s -r \"%s\"",
                        MYSQL_DUMP_PATH, usuario, banco, BACKUP_PATH);
            } else {
                comando = String.format("\"%s\" -u%s -p%s %s -r \"%s\"",
                        MYSQL_DUMP_PATH, usuario, senha, banco, BACKUP_PATH);
            }

            // Executar comando
            Process processo = Runtime.getRuntime().exec(comando);
            int retorno = processo.waitFor();

            if (retorno == 0) {
                // Se o backup for realizado com sucesso
               // JOptionPane.showMessageDialog(null, "Backup realizado com sucesso!");
            } else {
               // JOptionPane.showMessageDialog(null, "Erro ao fazer backup! Verifique se o mysqldump está correto.");
            }
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }

    private void apagarBancoDeDados() {
        try {
            Connection conexao = DriverManager.getConnection("jdbc:mysql://localhost/", usuario, senha);
            Statement stmt = conexao.createStatement();

            // Apagar o banco de dados
            String sql = "DROP DATABASE " + banco;
            stmt.executeUpdate(sql);

            JOptionPane.showMessageDialog(null, "A base de dados foi apagada devido à expiração da licença!");

            stmt.close();
            conexao.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Erro ao apagar a base de dados: " + e.getMessage());
        }
    }

    public Connection conectar() {
        try {
            c = DriverManager.getConnection("jdbc:mysql://localhost/" + banco, usuario, senha);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }
        return c;
    }

    public int cadastrar_dado(String sql) {
        int a = 0;
        try (PreparedStatement ps = this.c.prepareStatement(sql)) {
            a = ps.executeUpdate();
            ps.close();
            this.c.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e);

        }
        return a;
    }

    public void mensagem(String sms) {
        JOptionPane.showMessageDialog(null, sms);
    }
}
