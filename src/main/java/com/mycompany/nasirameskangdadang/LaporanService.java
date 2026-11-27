
package com.mycompany.nasirameskangdadang;

import java.awt.Component;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import javax.swing.*;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.view.JasperViewer;

public class LaporanService {

    static JasperPrint buatLaporan() throws Exception {
        try (
            InputStream file = LaporanService.class.getResourceAsStream(
                "/reports/LaporanPenjualan.jrxml");
            InputStream logo = LaporanService.class.getResourceAsStream(
                "/images/LogoIMG.png");
            Connection koneksi = Koneksi.getConnection()
        ) {
            if(file == null)
                throw new Exception("File laporan tidak ditemukan!");

            JasperReport laporan =
                JasperCompileManager.compileReport(file);

            Map<String,Object> parameter = new HashMap<>();
            if(logo != null)
                parameter.put("LOGO_IMAGE", logo);

            return JasperFillManager.fillReport(
                laporan, parameter, koneksi);
        }
    }

    public static void buka(Component parent) {
        try {
            JasperViewer.viewReport(buatLaporan(), false);
        } catch(Exception e) {
            error(parent, e);
        }
    }

    public static void eksporPDF(Component parent) {
        JFileChooser pilih = new JFileChooser();
        pilih.setDialogTitle("Simpan Laporan Penjualan");
        pilih.setSelectedFile(
            new java.io.File("LaporanPenjualan.pdf"));

        if(pilih.showSaveDialog(parent) != JFileChooser.APPROVE_OPTION)
            return;

        try {
            String path = pilih.getSelectedFile().getAbsolutePath();
            if(!path.toLowerCase().endsWith(".pdf"))
                path += ".pdf";

            JasperExportManager.exportReportToPdfFile(
                buatLaporan(), path);

            JOptionPane.showMessageDialog(parent,
                "Laporan berhasil diekspor!\n" + path,
                "Export PDF", JOptionPane.INFORMATION_MESSAGE);

        } catch(Exception e) {
            error(parent, e);
        }
    }

    static void error(Component parent, Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(parent,
            "Gagal memproses laporan:\n" + e.getMessage(),
            "Error Laporan", JOptionPane.ERROR_MESSAGE);
    }
}
