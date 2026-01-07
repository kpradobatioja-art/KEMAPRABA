
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

    public class NEGOCIO {

        static class Producto {
            String nombre;
            double precio;
            int stock;

            Producto(String n, double p, int s) {
                nombre = n;
                precio = p;
                stock = s;
            }
        }

        ArrayList<Producto> productos = new ArrayList<>();
        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{"Nombre", "Precio", "Stock"}, 0);

        double totalGeneral = 0;

        public NEGOCIO() {

            JFrame frame = new JFrame("NEGOCIO - Sistema de Ventas");
            frame.setSize(750, 500);
            frame.setLocationRelativeTo(null);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // ===== FONDO =====
            ImageIcon icon = new ImageIcon("fondo.png"); // pon la imagen en el proyecto
            JLabel fondo = new JLabel(icon);
            fondo.setLayout(new BorderLayout());
            frame.setContentPane(fondo);

            // ===== TABLA =====
            JTable tabla = new JTable(modelo);
            JScrollPane scroll = new JScrollPane(tabla);
            scroll.setOpaque(false);
            scroll.getViewport().setOpaque(false);
            fondo.add(scroll, BorderLayout.CENTER);

            // ===== CAMPOS =====
            JTextField txtNombre = new JTextField(8);
            JTextField txtPrecio = new JTextField(6);
            JTextField txtStock = new JTextField(5);
            JTextField txtCantidad = new JTextField(5);

            JLabel lblTotal = new JLabel("Total vendido: $0.00");
            lblTotal.setForeground(Color.WHITE);

            JButton btnAgregar = new JButton("Agregar");
            JButton btnVender = new JButton("Vender");

            // ===== PANEL SUPERIOR =====
            JPanel top = new JPanel();
            top.setOpaque(false);
            top.add(new JLabel("Nombre"));
            top.add(txtNombre);
            top.add(new JLabel("Precio"));
            top.add(txtPrecio);
            top.add(new JLabel("Stock"));
            top.add(txtStock);
            top.add(btnAgregar);

            // ===== PANEL INFERIOR =====
            JPanel bottom = new JPanel();
            bottom.setOpaque(false);
            bottom.add(new JLabel("Cantidad"));
            bottom.add(txtCantidad);
            bottom.add(btnVender);
            bottom.add(lblTotal);

            fondo.add(top, BorderLayout.NORTH);
            fondo.add(bottom, BorderLayout.SOUTH);

            // ================== AGREGAR PRODUCTO ==================
            btnAgregar.addActionListener(e -> {

                String nombre = txtNombre.getText().trim();
                String precioTxt = txtPrecio.getText().trim().replace(",", ".");
                String stockTxt = txtStock.getText().trim();

                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Ingrese el nombre");
                    return;
                }

                double precio;
                int stock;

                try {
                    precio = Double.parseDouble(precioTxt);
                    stock = Integer.parseInt(stockTxt);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Precio o stock inválido");
                    return;
                }

                Producto p = new Producto(nombre, precio, stock);
                productos.add(p);
                modelo.addRow(new Object[]{p.nombre, p.precio, p.stock});

                txtNombre.setText("");
                txtPrecio.setText("");
                txtStock.setText("");
            });

            // ================== VENDER + FACTURA ==================
            btnVender.addActionListener(e -> {

                int fila = tabla.getSelectedRow();
                if (fila == -1) {
                    JOptionPane.showMessageDialog(frame, "Seleccione un producto");
                    return;
                }

                int cantidad;
                try {
                    cantidad = Integer.parseInt(txtCantidad.getText().trim());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Cantidad inválida");
                    return;
                }

                Producto p = productos.get(fila);

                if (cantidad > p.stock) {
                    JOptionPane.showMessageDialog(frame, "Stock insuficiente");
                    return;
                }

                double totalVenta = cantidad * p.precio;

                // descontar stock
                p.stock -= cantidad;
                modelo.setValueAt(p.stock, fila, 2);

                totalGeneral += totalVenta;
                lblTotal.setText("Total vendido: $" + String.format("%.2f", totalGeneral));

                txtCantidad.setText("");

                // ===== FACTURA =====
                String factura =
                        "********* FACTURA *********\n" +
                                "Producto: " + p.nombre + "\n" +
                                "Precio: $" + p.precio + "\n" +
                                "Cantidad: " + cantidad + "\n" +
                                "---------------------------\n" +
                                "Total venta: $" + String.format("%.2f", totalVenta) + "\n" +
                                "---------------------------\n" +
                                "Total acumulado: $" + String.format("%.2f", totalGeneral) + "\n" +
                                "***************************";

                JOptionPane.showMessageDialog(frame, factura, "Factura", JOptionPane.INFORMATION_MESSAGE);
            });

            frame.setVisible(true);
        }

        public static void main(String[] args) {
            new NEGOCIO();
        }
    }
