package expertostech.calculadora;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public abstract class CalculadoraForm extends JFrame {

    private static final int TAMANHO_TXT = 15;

    protected JPanel pnlForm;
    protected JPanel pnlRodape;

    protected JButton btnCalcular;
    protected JButton btnLimpar;
    protected JButton btnFechar;

    // Capital
    protected JLabel lblCapital;
    protected JTextField txtCapital;
    // Taxa Juros
    protected JLabel lblTaxaJuros;
    protected JTextField txtTaxaJuros;
    // Periodo
    protected JLabel lblPeriodo;
    protected JTextField txtPeriodo;
    // Montante
    protected JLabel lblMontante;
    protected JTextField txtMontante;

    public CalculadoraForm() {
        this.inicializar();
        this.eventos();
    }

    private void inicializar() {
        this.setTitle("Calculadora Juros Composto");
        this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        this.getContentPane().setLayout(new BorderLayout());
        this.setResizable(true);
        this.setLocationRelativeTo(null);

        this.getContentPane().add(getPnlForm(), BorderLayout.CENTER);
        this.getContentPane().add(getPnlRodape(), BorderLayout.PAGE_END);
        //this.pack();
    }

    protected abstract void btnCalcularClick(ActionEvent ev);
    protected abstract void btnLimparClick(ActionEvent ev);
    protected abstract void btnFecharClick(ActionEvent ev);

    private void eventos() {
        btnCalcular.addActionListener(this::btnCalcularClick);
        btnLimpar.addActionListener(this::btnLimparClick);
        btnFechar.addActionListener(this::btnFecharClick);
    }

    public JPanel getPnlForm() {
        if (pnlForm == null) {
            //pnlForm = new JPanel(new GridLayout());
            pnlForm = new JPanel(new BorderLayout());
            pnlForm.setBorder(BorderFactory.createEmptyBorder(5,5,5,5));

            JTabbedPane tabbedPane = new JTabbedPane();

            // Tab Calculadora
            //JPanel calculadoraPanel = new JPanel(new GridLayout(4, 2, 5, 5));
            JPanel calculadoraPanel = new JPanel(new GridBagLayout());

            lblCapital = new JLabel("Capital");
            txtCapital = new JTextField(TAMANHO_TXT);

            lblTaxaJuros = new JLabel("Taxa Juros");
            txtTaxaJuros = new JTextField(TAMANHO_TXT);

            lblPeriodo = new JLabel("Periodo");
            txtPeriodo = new JTextField(TAMANHO_TXT);

            lblMontante = new JLabel("Montante");
            txtMontante = new JTextField(TAMANHO_TXT);
            txtMontante.setEditable(false);

            /*
            calculadoraPanel.add(lblCapital);
            calculadoraPanel.add(txtCapital);

            calculadoraPanel.add(lblTaxaJuros);
            calculadoraPanel.add(txtTaxaJuros);

            calculadoraPanel.add(lblPeriodo);
            calculadoraPanel.add(txtPeriodo);

            calculadoraPanel.add(lblMontante);
            calculadoraPanel.add(txtMontante);
            */

            GridBagConstraints gbc = new GridBagConstraints();
            gbc.insets = new Insets(5, 5, 5, 5);
            gbc.anchor = GridBagConstraints.WEST;

            gbc.gridx = 0; gbc.gridy = 0;
            calculadoraPanel.add(lblCapital, gbc);
            gbc.gridx = 1;
            calculadoraPanel.add(txtCapital, gbc);

            gbc.gridx = 0; gbc.gridy = 1;
            calculadoraPanel.add(lblTaxaJuros, gbc);
            gbc.gridx = 1;
            calculadoraPanel.add(txtTaxaJuros, gbc);
            gbc.gridx = 0; gbc.gridy = 2;
            calculadoraPanel.add(lblPeriodo, gbc);
            gbc.gridx = 1;
            calculadoraPanel.add(txtPeriodo, gbc);
            gbc.gridx = 0; gbc.gridy = 3;
            calculadoraPanel.add(lblMontante, gbc);
            gbc.gridx = 1;
            calculadoraPanel.add(txtMontante, gbc);

            tabbedPane.addTab("Calculadora", calculadoraPanel);

            // Tab Sobre
            JPanel sobrePanel = new JPanel();
            sobrePanel.add(new JLabel("Aplicativo para testes de Swing"));

            tabbedPane.addTab("Sobre", sobrePanel);

            // Tab Componentes
            JPanel componentesPanel = new JPanel();

            componentesPanel.setLayout(new BoxLayout(componentesPanel, BoxLayout.Y_AXIS));

            JScrollPane scrollPane = new JScrollPane(componentesPanel);


            componentesPanel.add(new JLabel("Label"));
            componentesPanel.add(new JTextField("TextField", TAMANHO_TXT));
            componentesPanel.add(new JButton("Button"));
            componentesPanel.add(new JCheckBox("CheckBox"));
            componentesPanel.add(new JRadioButton("RadioButton"));
            // Incluir um novo JRadioButton no mesmo grupo
            JRadioButton radio2 = new JRadioButton("RadioButton 2");
            ButtonGroup bg = new ButtonGroup();
            bg.add(radio2);
            bg.add((JRadioButton)componentesPanel.getComponent(componentesPanel.getComponentCount() - 1));
            componentesPanel.add(radio2);
            componentesPanel.add(new JTextArea("TextArea", 5, TAMANHO_TXT));
            componentesPanel.add(new JScrollPane(new JTextArea("TextArea com Scroll", 5, TAMANHO_TXT)));

            String[] comboItems = { "Item 1", "Item 2", "Item 3" };
            componentesPanel.add(new JComboBox<>(comboItems));


            pnlForm.add(tabbedPane, BorderLayout.CENTER);
            scrollPane.setViewportView(componentesPanel);
            tabbedPane.addTab("Componentes", scrollPane);

        }

        return pnlForm;
    }

    public JPanel getPnlRodape() {
        if (pnlRodape == null) {
            pnlRodape = new JPanel(new FlowLayout(FlowLayout.CENTER));

            btnCalcular = new JButton("Calcular");
            btnLimpar = new JButton("Limpar");
            btnFechar = new JButton("Fechar");

            pnlRodape.add(btnCalcular);
            pnlRodape.add(btnLimpar);
            pnlRodape.add(btnFechar);
        }
        return pnlRodape;
    }
}
