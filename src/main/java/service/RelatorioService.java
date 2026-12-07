package service;

import dao.ContatoDAO;
import model.Contato;
import org.openpdf.text.*;
import org.openpdf.text.Font;
import org.openpdf.text.pdf.PdfPTable;
import org.openpdf.text.pdf.PdfWriter;

import java.awt.*;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class RelatorioService {
    private final ContatoDAO contatoDAO = new ContatoDAO();

    public void gerarRelatorioContatos()
            throws SQLException, IOException, DocumentException {

        List<Contato> contatos = contatoDAO.listarTodos();

        File pasta = new File(
                System.getProperty("user.home"),
                "Agenda/relatorios"
        );

        if (!pasta.exists()) {
            pasta.mkdirs();
        }

        File arquivo = new File(pasta, "relatorio_contatos.pdf");

        Document documento = new Document();

        try {
            PdfWriter.getInstance(
                    documento,
                    new FileOutputStream(arquivo)
            );

            documento.open();

            Font fonteTitulo = new Font(
                    Font.HELVETICA, 18, Font.BOLD
            );

            Paragraph titulo = new Paragraph(
                    "RELATÓRIO DE CONTATOS", fonteTitulo
            );

            titulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(titulo);

            DateTimeFormatter formato =
                    DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

            String dataHora =
                    LocalDateTime.now().format(formato);

            Paragraph data = new Paragraph(
                    "Data de emissão: " + dataHora
            );

            data.setAlignment(Element.ALIGN_CENTER);
            documento.add(data);

            documento.add(new Paragraph(" "));

            PdfPTable tabela = new PdfPTable(3);

            tabela.setWidths(new float[]{0.5f, 4.0f, 2.0f});
            tabela.setWidthPercentage(100);

            tabela.addCell("ID");
            tabela.addCell("Nome");
            tabela.addCell("Telefone");

            for (Contato contato : contatos) {
                tabela.addCell(String.valueOf(contato.getIdContato()));
                tabela.addCell(contato.getNome());
                tabela.addCell(contato.getFone());
            }

            documento.add(tabela);

            documento.add(new Paragraph(" "));

            Font fonteTotal = new Font(
                    Font.HELVETICA, 10, Font.BOLD
            );

            Paragraph total = new Paragraph(
                    "Total de contatos: " + contatos.size(),
                    fonteTotal
            );

            total.setAlignment(Element.ALIGN_RIGHT);
            documento.add(total);

        } finally {
            if (documento.isOpen()) {
                documento.close();
            }
        }

        if (Desktop.isDesktopSupported()
                && Desktop.getDesktop().isSupported(Desktop.Action.OPEN)) {

            Desktop.getDesktop().open(arquivo);
        }
    }
}
