package vista;

import java.awt.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumnModel;
import controlador.GestionTurnos;
import controlador.GestionTurnosInterface;
import modelo.dto.PanelDTO;

public class Monitor extends JFrame {

    private static final long serialVersionUID = 1L;
    private static final String[] columnNames = {"Servicio", "Mesa", "Número"}; 
    private JTable table;
    private JLabel logoLabel;
    private ImageIcon logo = new ImageIcon("./res/logo.png"); // Asegúrate de tener esta imagen
    private ImageIcon background = new ImageIcon("./res/fondo.png");
    private JLabel registroActivoLabel;
    private JLabel numeroActivoLabel;

    public Monitor() {
        super("Monitor de Turnos");
    
        // Configuración básica de la ventana
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        
    
        // Inicializa el registroActivoLabel antes de añadirlo
        registroActivoLabel = new JLabel("Departamento: ---", JLabel.CENTER);
        registroActivoLabel.setFont(new Font("SansSerif", Font.BOLD, 82));
        registroActivoLabel.setForeground(Color.BLACK);
        registroActivoLabel.setHorizontalAlignment(SwingConstants.CENTER);
        registroActivoLabel.setVerticalAlignment(SwingConstants.NORTH);
        numeroActivoLabel = new JLabel("Número", JLabel.CENTER);
        numeroActivoLabel.setVerticalAlignment(SwingConstants.NORTH);
        numeroActivoLabel.setFont(new Font("SansSerif", Font.BOLD, 122));
        numeroActivoLabel.setForeground(Color.RED);
        // Panel superior para el logo
        JPanel logoPanel = new JPanel();
        logoPanel.setPreferredSize(new Dimension(100, 530)); // Espacio reservado para el logo
        logoPanel.setLayout(new BorderLayout());
        logoPanel.setBackground(Color.WHITE); // Fondo del espacio para el logo
        logoLabel = new JLabel(new ImageIcon("./res/logo.png")); // Carga del logo
        logoPanel.add(logoLabel, BorderLayout.WEST); // Añade el logo al lado izquierdo
        logoPanel.add(registroActivoLabel, BorderLayout.CENTER); // Añade el registro activo a la derecha
        logoPanel.add(numeroActivoLabel, BorderLayout.SOUTH);

        add(logoPanel, BorderLayout.NORTH); // Añade el panel superior al diseño principal
    
        // Panel central para el contenido
        JPanel contentPanel = new JPanel(new BorderLayout());
        add(contentPanel, BorderLayout.CENTER);
    
        // Tabla en el centro del contenido
        String[][] grid = new String[6][3]; // Ejemplo de datos para la tabla
        String[] columnNames = {"Servicio", "Mesa", "Número"};
        table = new JTable(grid, columnNames);
        initializeTable();
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setPreferredSize(new Dimension(960, 480));
        contentPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Estilo adicional de la tabla
        styleTable();
    }

    private void initializeTable() {
        String[][] grid = new String[6][3];
        GestionTurnosInterface gestionTurnos = new GestionTurnos();
        List<PanelDTO> datos = gestionTurnos.listadoPanelDTO();
        int fila = 0;
        for (PanelDTO dato : datos) {
            grid[fila][0] = dato.getServicio().getServ_nombre();
            grid[fila][1] = dato.getMesa().getMesa_nombre();
            grid[fila][2] = dato.getServicio().getServ_letra() + dato.getCola().getCola_numero();
            fila++;
        }
        table = new JTable(grid, columnNames);
        
        if (!datos.isEmpty()) {
            PanelDTO registroActivo = datos.get(0); // El primer registro (el más reciente)
            registroActivoLabel.setText(String.format(
            "<html><div style='text-align: center;'>%s</div></html>",
            registroActivo.getServicio().getServ_nombre()));
            numeroActivoLabel.setText(String.format("<html><div style='text-align:center;'>Número %s <hr\\> %s<br\\></div></html>", registroActivo.getServicio().getServ_letra() + registroActivo.getCola().getCola_numero(),registroActivo.getMesa().getMesa_nombre() ));
        } else {
            registroActivoLabel.setText("Registro Activo: ---");
        }
    }

    private void styleTable() {
        table.setDefaultRenderer(Object.class, new RenderCeldas());
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 36));
        table.setFont(new Font("SansSerif", Font.PLAIN, 34));
        table.setRowHeight(60);
        
        // Ajustar el ancho de las columnas
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);

        TableColumnModel columnModel = table.getColumnModel();
        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            columnModel.getColumn(i).setPreferredWidth(150);
        }
        


    }

    class BackgroundPanel extends JPanel {
        private Image backgroundImage;

        public BackgroundPanel(Image backgroundImage) {
            this.backgroundImage = backgroundImage;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    public void actualizar() {
        DefaultTableModel modelo = new DefaultTableModel(null, columnNames);
        GestionTurnosInterface gestionTurnos = new GestionTurnos();
        List<PanelDTO> datos = gestionTurnos.listadoPanelDTO();
        String[] fila = new String[3];
        for (PanelDTO dato : datos) {
            fila[0] = dato.getServicio().getServ_nombre();
            fila[1] = dato.getMesa().getMesa_nombre();
            fila[2] = dato.getServicio().getServ_letra() + dato.getCola().getCola_numero();
            modelo.addRow(fila);
        }

        if (!datos.isEmpty()) {
            PanelDTO registroActivo = datos.get(0); // El primer registro (el más reciente)
            registroActivoLabel.setText(String.format(
            "<html><div style='text-align: center;'>%s</div></html>",
            registroActivo.getServicio().getServ_nombre()));
            numeroActivoLabel.setText(String.format("<html><div style='text-align:center;'>Número %s <hr\\> %s<br\\></div></html>", registroActivo.getServicio().getServ_letra() + registroActivo.getCola().getCola_numero(),registroActivo.getMesa().getMesa_nombre() ));
            /*
            registroActivoLabel.setText(String.format(
                "<html><div style='text-align: center;'>Registro Activo: %s<br>%s (%s)</div></html>",
                registroActivo.getServicio().getServ_letra() + registroActivo.getCola().getCola_numero(),
                registroActivo.getMesa().getMesa_nombre(),
                registroActivo.getServicio().getServ_nombre()
            )); */
        } else {
            registroActivoLabel.setText("Registro Activo: ---");
        }
        

        table.setModel(modelo);
        modelo.fireTableDataChanged();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Monitor monitor = new Monitor();
            monitor.setVisible(true);
        });
    }
}
