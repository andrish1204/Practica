package models;

import com.itextpdf.text.BaseColor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import javax.swing.JOptionPane;

/**
 *
 * @author Dell
 */
public class GeneradorPDF {

    ConexionMysql conexion;

    public GeneradorPDF(ConexionMysql conexion) {
        this.conexion = conexion;
    }

    public void generarPdfNominaMensual(String anio, String mes) {
        Document documento = new Document(PageSize.A4);

        try {
            String ruta = System.getProperty("user.home");
            PdfWriter.getInstance(documento, new FileOutputStream(ruta + "/Desktop/Reporte_nomina_" + anio + "_" + mes + ".pdf"));
            documento.open();

            // Logo y encabezado del documento
            Image logo = Image.getInstance("src/img/logo_ocm_doc.png");  // Cambia a la ruta de tu logo
            logo.scaleToFit(80, 80);
            logo.setAlignment(Element.ALIGN_LEFT);

            Paragraph headerText = new Paragraph("Reporte de Nómina Mensual - " + mes + "/" + anio,
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.BLACK));
            headerText.setAlignment(Element.ALIGN_CENTER);

            PdfPTable headerTable = new PdfPTable(2);
            headerTable.setWidthPercentage(100);
            headerTable.setSpacingAfter(20);
            headerTable.getDefaultCell().setBorder(Rectangle.NO_BORDER);
            headerTable.setWidths(new int[]{1, 3});

            headerTable.addCell(logo);
            headerTable.addCell(headerText);
            documento.add(headerTable);

            documento.add(new Paragraph("\n"));

            // Tabla de contenido de la nómina (sin columna de ID Nómina)
            PdfPTable tabla = new PdfPTable(6);  // Cambiado a 6 columnas
            tabla.setWidthPercentage(100);
            tabla.setSpacingBefore(10f);
            tabla.setSpacingAfter(10f);
            tabla.setWidths(new float[]{3, 2, 2, 2, 2, 2});

            // Encabezados de la tabla sin "ID Nómina"
            Font headerTableFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
            PdfPCell cell;
            BaseColor headerBgColor = new BaseColor(0, 102, 204);  // Azul corporativo para el fondo

            String[] headers = {"Nombre", "Puesto", "Prestaciones", "Horas Trabajadas", "Fecha", "Total Neto"};
            for (String header : headers) {
                cell = new PdfPCell(new Phrase(header, headerTableFont));
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell.setBackgroundColor(headerBgColor);
                tabla.addCell(cell);
            }

            // Contenido de la tabla
            try {
                Connection con = conexion.establecerConexion();
                PreparedStatement pst = con.prepareStatement("SELECT \n"
                        + "    CONCAT(e.nombre, ' ', e.apellido1, ' ', e.apellido2) AS Nombre,\n"
                        + "    p.nombre AS Puesto,\n"
                        + "    n.total_prestaciones AS Prestaciones,\n"
                        + "    n.total_horas_trabajadas AS Horas_Trabajadas,\n"
                        + "    n.fecha AS Fecha,\n"
                        + "    n.total_neto AS Total_Neto\n"
                        + "FROM \n"
                        + "    nomina n\n"
                        + "JOIN \n"
                        + "    empleado e ON n.id_empleado = e.id_empleado\n"
                        + "JOIN \n"
                        + "    puesto p ON e.puesto = p.id_puesto\n"
                        + "WHERE \n"
                        + "    YEAR(n.fecha) = " + anio + " AND MONTH(n.fecha) = " + mes + "\n"
                        + "ORDER BY \n"
                        + "    e.apellido1 ASC;");
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    tabla.addCell(rs.getString("Nombre"));
                    tabla.addCell(rs.getString("Puesto"));
                    tabla.addCell(String.valueOf(rs.getFloat("Prestaciones")));
                    tabla.addCell(String.valueOf(rs.getInt("Horas_Trabajadas")));
                    tabla.addCell(String.valueOf(rs.getTimestamp("Fecha")));
                    tabla.addCell(String.valueOf(rs.getFloat("Total_Neto")));
                }

                documento.add(tabla);

                // Sección de firma al final del documento
                documento.add(new Paragraph("\n\n\n"));
                Paragraph firma = new Paragraph("__________________________",
                        FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.BLACK));
                firma.setAlignment(Element.ALIGN_CENTER);

                Paragraph jefeRRHH = new Paragraph("Firma Jefe de Recursos Humanos",
                        FontFactory.getFont(FontFactory.HELVETICA, 10, BaseColor.GRAY));
                jefeRRHH.setAlignment(Element.ALIGN_CENTER);

                documento.add(firma);
                documento.add(jefeRRHH);

                documento.close();
                JOptionPane.showMessageDialog(null, "Documento generado con éxito.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al generar el documento: " + e.toString());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al generar el documento: " + e.toString());
        }
    }

    public void generarPdfNominaAnual(String anio) {
        Document documento = new Document(PageSize.A4);

        try {
            String ruta = System.getProperty("user.home");
            PdfWriter.getInstance(documento, new FileOutputStream(ruta + "/Desktop/Reporte_nomina_anual_" + anio + ".pdf"));
            documento.open();

            // Logo y encabezado del documento
            Image logo = Image.getInstance("src/img/logo_ocm_doc.png");  // Cambia a la ruta de tu logo
            logo.scaleToFit(80, 80);
            logo.setAlignment(Element.ALIGN_LEFT);

            Paragraph headerText = new Paragraph("Reporte de Nómina Anual - " + anio,
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.BLACK));
            headerText.setAlignment(Element.ALIGN_CENTER);

            PdfPTable headerTable = new PdfPTable(2);
            headerTable.setWidthPercentage(100);
            headerTable.setSpacingAfter(20);
            headerTable.getDefaultCell().setBorder(Rectangle.NO_BORDER);
            headerTable.setWidths(new int[]{1, 3});

            headerTable.addCell(logo);
            headerTable.addCell(headerText);
            documento.add(headerTable);

            documento.add(new Paragraph("\n"));

            // Tabla de contenido de la nómina
            PdfPTable tabla = new PdfPTable(6);
            tabla.setWidthPercentage(100);
            tabla.setSpacingBefore(10f);
            tabla.setSpacingAfter(10f);
            tabla.setWidths(new float[]{3, 2, 2, 2, 2, 2});

            // Encabezados de la tabla con fondo de color y estilo de fuente
            Font headerTableFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
            PdfPCell cell;
            BaseColor headerBgColor = new BaseColor(0, 102, 204);  // Azul corporativo para el fondo

            String[] headers = {"Nombre", "Puesto", "Prestaciones", "Horas Trabajadas", "Fecha", "Total Neto"};
            for (String header : headers) {
                cell = new PdfPCell(new Phrase(header, headerTableFont));
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell.setBackgroundColor(headerBgColor);
                tabla.addCell(cell);
            }

            // Contenido de la tabla
            try {
                Connection con = conexion.establecerConexion();
                PreparedStatement pst = con.prepareStatement("SELECT \n"
                        + "    CONCAT(e.nombre, ' ', e.apellido1, ' ', e.apellido2) AS Nombre,\n"
                        + "    p.nombre AS Puesto,\n"
                        + "    n.total_prestaciones AS Prestaciones,\n"
                        + "    n.total_horas_trabajadas AS Horas_Trabajadas,\n"
                        + "    n.fecha AS Fecha,\n"
                        + "    n.total_neto AS Total_Neto\n"
                        + "FROM \n"
                        + "    nomina n\n"
                        + "JOIN \n"
                        + "    empleado e ON n.id_empleado = e.id_empleado\n"
                        + "JOIN \n"
                        + "    puesto p ON e.puesto = p.id_puesto\n"
                        + "WHERE \n"
                        + "    YEAR(n.fecha) = " + anio + ";");
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    tabla.addCell(rs.getString("Nombre"));
                    tabla.addCell(rs.getString("Puesto"));
                    tabla.addCell(String.valueOf(rs.getFloat("Prestaciones")));
                    tabla.addCell(String.valueOf(rs.getInt("Horas_Trabajadas")));
                    tabla.addCell(String.valueOf(rs.getTimestamp("Fecha")));
                    tabla.addCell(String.valueOf(rs.getFloat("Total_Neto")));
                }

                documento.add(tabla);

                // Sección de firma al final del documento
                documento.add(new Paragraph("\n\n\n"));
                Paragraph firma = new Paragraph("__________________________",
                        FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.BLACK));
                firma.setAlignment(Element.ALIGN_CENTER);

                Paragraph jefeRRHH = new Paragraph("Firma Jefe de Recursos Humanos",
                        FontFactory.getFont(FontFactory.HELVETICA, 10, BaseColor.GRAY));
                jefeRRHH.setAlignment(Element.ALIGN_CENTER);

                documento.add(firma);
                documento.add(jefeRRHH);

                documento.close();
                JOptionPane.showMessageDialog(null, "Documento generado con éxito.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al generar el documento: " + e.toString());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al generar el documento: " + e.toString());
        }
    }

    public void generarPdfNominaDepartamento(String anio, String mes, String departamento, String departamentoNum) {
        Document documento = new Document(PageSize.A4);

        try {
            String ruta = System.getProperty("user.home");
            PdfWriter.getInstance(documento, new FileOutputStream(ruta + "/Desktop/Reporte_nomina_departamento_" + departamento + "_" + mes + "_" + anio + ".pdf"));
            documento.open();

            // Logo y encabezado del documento
            Image logo = Image.getInstance("src/img/logo_ocm_doc.png");  // Cambia a la ruta de tu logo
            logo.scaleToFit(80, 80);
            logo.setAlignment(Element.ALIGN_LEFT);

            Paragraph headerText = new Paragraph("Reporte de Nómina Mensual del departamento " + departamento + " - " + mes + "/" + anio,
                    FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18, BaseColor.BLACK));
            headerText.setAlignment(Element.ALIGN_CENTER);

            PdfPTable headerTable = new PdfPTable(2);
            headerTable.setWidthPercentage(100);
            headerTable.setSpacingAfter(20);
            headerTable.getDefaultCell().setBorder(Rectangle.NO_BORDER);
            headerTable.setWidths(new int[]{1, 3});

            headerTable.addCell(logo);
            headerTable.addCell(headerText);
            documento.add(headerTable);

            documento.add(new Paragraph("\n"));

            // Tabla de contenido de la nómina
            PdfPTable tabla = new PdfPTable(6); // Cambiado a 6 columnas
            tabla.setWidthPercentage(100);
            tabla.setSpacingBefore(10f);
            tabla.setSpacingAfter(10f);
            tabla.setWidths(new float[]{3, 2, 2, 2, 2, 2}); // Ajuste de ancho de columnas

            // Encabezados de la tabla con fondo de color y estilo de fuente
            Font headerTableFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.WHITE);
            PdfPCell cell;
            BaseColor headerBgColor = new BaseColor(0, 102, 204);  // Azul corporativo para el fondo

            String[] headers = {"Nombre", "Puesto", "Prestaciones", "Horas Trabajadas", "Fecha", "Total Neto"};
            for (String header : headers) {
                cell = new PdfPCell(new Phrase(header, headerTableFont));
                cell.setHorizontalAlignment(Element.ALIGN_CENTER);
                cell.setBackgroundColor(headerBgColor);
                tabla.addCell(cell);
            }

            // Contenido de la tabla
            try {
                Connection con = conexion.establecerConexion();
                PreparedStatement pst = con.prepareStatement("SELECT \n"
                        + "    CONCAT(e.nombre, ' ', e.apellido1, ' ', e.apellido2) AS Nombre,\n"
                        + "    p.nombre AS Puesto,\n"
                        + "    n.total_prestaciones AS Prestaciones,\n"
                        + "    n.total_horas_trabajadas AS Horas_Trabajadas,\n"
                        + "    n.fecha AS Fecha,\n"
                        + "    n.total_neto AS Total_Neto\n"
                        + "FROM \n"
                        + "    nomina n\n"
                        + "JOIN \n"
                        + "    empleado e ON n.id_empleado = e.id_empleado\n"
                        + "JOIN \n"
                        + "    puesto p ON e.puesto = p.id_puesto\n"
                        + "JOIN \n"
                        + "    departamento d ON p.id_departamento = d.id_departamento\n"
                        + "WHERE \n"
                        + "    YEAR(n.fecha) = " + anio + " \n"
                        + "    AND MONTH(n.fecha) = " + mes + "\n"
                        + "    AND d.id_departamento = " + departamentoNum + "\n"
                        + "ORDER BY \n"
                        + "    e.id_empleado;");
                ResultSet rs = pst.executeQuery();

                while (rs.next()) {
                    tabla.addCell(rs.getString("Nombre"));
                    tabla.addCell(rs.getString("Puesto"));
                    tabla.addCell(String.valueOf(rs.getFloat("Prestaciones")));
                    tabla.addCell(String.valueOf(rs.getInt("Horas_Trabajadas")));
                    tabla.addCell(String.valueOf(rs.getTimestamp("Fecha")));
                    tabla.addCell(String.valueOf(rs.getFloat("Total_Neto")));
                }

                documento.add(tabla);

                // Sección de firma al final del documento
                documento.add(new Paragraph("\n\n\n"));
                Paragraph firma = new Paragraph("__________________________",
                        FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.BLACK));
                firma.setAlignment(Element.ALIGN_CENTER);

                Paragraph jefeRRHH = new Paragraph("Firma Jefe de Recursos Humanos",
                        FontFactory.getFont(FontFactory.HELVETICA, 10, BaseColor.GRAY));
                jefeRRHH.setAlignment(Element.ALIGN_CENTER);

                documento.add(firma);
                documento.add(jefeRRHH);

                documento.close();
                JOptionPane.showMessageDialog(null, "Documento generado con éxito.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error al generar el documento: " + e.toString());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al generar el documento: " + e.toString());
        }
    }
    
}
