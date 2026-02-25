package implementacoes;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextPane;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.DefaultComboBoxModel;
import grafos.*;
import javax.swing.JEditorPane;
import javax.swing.JFormattedTextField;
import javax.swing.JSpinner;
import java.awt.event.InputMethodListener;
import java.awt.event.InputMethodEvent;
import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeEvent;
import javax.swing.event.CaretListener;
import javax.swing.event.CaretEvent;
import java.awt.Panel;
import javax.swing.JDesktopPane;
import javax.swing.JMenuBar;
import java.awt.Window.Type;
import javax.swing.JCheckBox;
import javax.swing.SpinnerNumberModel;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.Graphics;
import java.awt.Shape;
import java.awt.geom.RoundRectangle2D;
import java.awt.GradientPaint;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.border.CompoundBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.MatteBorder;
import javax.swing.JTabbedPane;

public class MainFrame extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    private Grafo g;
    private TipoDeRepresentacao tipo;
    private Algoritmos alg;
    private String endArq;
    /**
     * @wbp.nonvisual location=498,39
     */
    private final ErrorFrame errorFrame = new ErrorFrame();
    /**
     * @wbp.nonvisual location=494,89
     */
    private final ResultFrame resultFrame = new ResultFrame();

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    MainFrame frame = new MainFrame();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public MainFrame() {
        errorFrame.setType(Type.UTILITY);
        errorFrame.getContentPane().setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        // Valor do exemplo inicial
        this.endArq = "Teste.txt";

        setTitle("Simulador de Grafos");
        setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 800, 600);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(20, 20, 20, 20));
        contentPane.setBackground(new Color(240, 240, 240));

        setContentPane(contentPane);

        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();

        JPanel panelCarregar = new JPanel();
        panelCarregar.setBackground(new Color(255, 255, 255));
        panelCarregar.setBorder(new MatteBorder(1, 1, 1, 1, new Color(200, 200, 200)));

        JTextPane txtEndArq = new JTextPane();
        txtEndArq.addCaretListener(new CaretListener() {
            public void caretUpdate(CaretEvent e) {
                endArq = txtEndArq.getText();
            }
        });
        txtEndArq.setText(this.endArq);
        txtEndArq.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        txtEndArq.setBackground(new Color(250, 250, 250));
        txtEndArq.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));

        JLabel lblNewLabel = new JLabel("Nome do arquivo a ser carregado:");
        lblNewLabel.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JTextArea txtContArq = new JTextArea();
        txtContArq.setBackground(new Color(250, 250, 250));
        txtContArq.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));

        JButton btnCarregarGrafo = new GradientButton("Carregar novo grafo");
        btnCarregarGrafo.setIcon(new ImageIcon("path/to/load_icon.png"));
        btnCarregarGrafo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    g = alg.carregarGrafo(endArq, tipo);
                    FileManager file = new FileManager();
                    ArrayList<String> entrada = file.stringReader(endArq);
                    txtContArq.setText("");
                    for (String linha : entrada)
                        txtContArq.setText(txtContArq.getText()+linha+"\n");
                } catch (Exception err) {
                    errorFrame.setLblErro("Erro ao carregar o arquivo especificado.\nCertifique-se de que o nome/endereço dele foi digitado corretamente.");
                    errorFrame.setVisible(true);
                }
            }
        });
        btnCarregarGrafo.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JComboBox comboTipo = new JComboBox();
        comboTipo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                tipo = (TipoDeRepresentacao) comboTipo.getSelectedItem();
            }
        });
        comboTipo.setModel(new DefaultComboBoxModel(TipoDeRepresentacao.values()));
        comboTipo.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        comboTipo.setBackground(new Color(250, 250, 250));
        comboTipo.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));

        JLabel lblTipoDeRepresentao = new JLabel("Tipo de representação do grafo:");
        lblTipoDeRepresentao.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JButton btnEscolherArquivo = new GradientButton("Escolher arquivo");
        btnEscolherArquivo.setIcon(new ImageIcon("path/to/file_icon.png"));
        btnEscolherArquivo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                FileNameExtensionFilter filter = new FileNameExtensionFilter("Text Files", "txt");
                fileChooser.setFileFilter(filter);
                int returnVal = fileChooser.showOpenDialog(MainFrame.this);
                if (returnVal == JFileChooser.APPROVE_OPTION) {
                    endArq = fileChooser.getSelectedFile().getAbsolutePath();
                    txtEndArq.setText(endArq);
                }
            }
        });
        btnEscolherArquivo.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        GroupLayout gl_panelCarregar = new GroupLayout(panelCarregar);
        gl_panelCarregar.setHorizontalGroup(
            gl_panelCarregar.createParallelGroup(Alignment.LEADING)
            .addGroup(gl_panelCarregar.createSequentialGroup()
                .addContainerGap()
                .addGroup(gl_panelCarregar.createParallelGroup(Alignment.LEADING, false)
                    .addComponent(txtEndArq, GroupLayout.DEFAULT_SIZE, 395, Short.MAX_VALUE)
                    .addGroup(gl_panelCarregar.createSequentialGroup()
                        .addComponent(lblTipoDeRepresentao, GroupLayout.PREFERRED_SIZE, 179, GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(ComponentPlacement.RELATED)
                        .addComponent(comboTipo, 0, 212, Short.MAX_VALUE))
                    .addComponent(btnCarregarGrafo, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblNewLabel, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnEscolherArquivo, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        gl_panelCarregar.setVerticalGroup(
            gl_panelCarregar.createParallelGroup(Alignment.LEADING)
            .addGroup(Alignment.TRAILING, gl_panelCarregar.createSequentialGroup()
                .addComponent(lblNewLabel, GroupLayout.PREFERRED_SIZE, 23, GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(ComponentPlacement.RELATED, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(txtEndArq, GroupLayout.PREFERRED_SIZE, 23, GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(ComponentPlacement.RELATED)
                .addComponent(btnEscolherArquivo)
                .addPreferredGap(ComponentPlacement.RELATED)
                .addGroup(gl_panelCarregar.createParallelGroup(Alignment.BASELINE)
                    .addComponent(lblTipoDeRepresentao, GroupLayout.PREFERRED_SIZE, 23, GroupLayout.PREFERRED_SIZE)
                    .addComponent(comboTipo, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(ComponentPlacement.RELATED)
                .addComponent(btnCarregarGrafo)
                .addContainerGap())
        );
        gl_panelCarregar.setAutoCreateContainerGaps(true);
        gl_panelCarregar.setAutoCreateGaps(true);
        panelCarregar.setLayout(gl_panelCarregar);

        JPanel panelVisualizar = new JPanel();
        panelVisualizar.setBackground(new Color(255, 255, 255));
        panelVisualizar.setBorder(new MatteBorder(1, 1, 1, 1, new Color(200, 200, 200)));

        JLabel lblNewLabel_1 = new JLabel("Texto carregado do arquivo:");
        lblNewLabel_1.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        FileManager file = new FileManager();
        ArrayList<String> entrada = file.stringReader(this.endArq);
        txtContArq.setText("");
        for (String linha : entrada)
            txtContArq.setText(txtContArq.getText()+linha+"\n");
        txtContArq.setEditable(false);
        txtContArq.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        GroupLayout gl_panelVisualizar = new GroupLayout(panelVisualizar);
        gl_panelVisualizar.setAutoCreateContainerGaps(true);
        gl_panelVisualizar.setAutoCreateGaps(true);
        gl_panelVisualizar.setHorizontalGroup(
            gl_panelVisualizar.createParallelGroup(Alignment.LEADING)
            .addGroup(gl_panelVisualizar.createSequentialGroup()
                .addContainerGap()
                .addGroup(gl_panelVisualizar.createParallelGroup(Alignment.LEADING)
                    .addComponent(txtContArq, GroupLayout.PREFERRED_SIZE, 399, GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblNewLabel_1))
                .addContainerGap(111, Short.MAX_VALUE))
        );
        gl_panelVisualizar.setVerticalGroup(
            gl_panelVisualizar.createParallelGroup(Alignment.LEADING)
            .addGroup(gl_panelVisualizar.createSequentialGroup()
                .addGap(4)
                .addComponent(lblNewLabel_1)
                .addPreferredGap(ComponentPlacement.RELATED)
                .addComponent(txtContArq, GroupLayout.PREFERRED_SIZE, 129, GroupLayout.PREFERRED_SIZE)
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelVisualizar.setLayout(gl_panelVisualizar);

        JPanel panelOperacoes = new JPanel();
        panelOperacoes.setBackground(new Color(255, 255, 255));
        panelOperacoes.setBorder(new MatteBorder(1, 1, 1, 1, new Color(200, 200, 200)));

        JLabel lblNewLabel_2 = new JLabel("Operações disponíveis:");
        lblNewLabel_2.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JButton btnNewButton_1 = new GradientButton("Ver AGM de Kruskal");
        btnNewButton_1.setIcon(new ImageIcon("path/to/kruskal_icon.png"));
        btnNewButton_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    resultFrame.setTitle("\"Ver AGM de Kruskal\"");
                    ArrayList<Aresta> AGM = (ArrayList<Aresta>) alg.agmUsandoKruskall(g);
                    String result = "Arestas da árvore mínima gerada:\n";
                    for (Aresta a : AGM)
                        result += "   "+a.origem().id()+" --"+a.peso()+"-> "+a.destino().id()+"\n";

                    result += "\n\nCusto da AGM: "+alg.custoDaArvoreGeradora(g, AGM);
                    resultFrame.setTxtResult(result);
                    resultFrame.setVisible(true);
                } catch (Exception err) {

                }
            }
        });
        btnNewButton_1.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JCheckBox chckPeso = new JCheckBox("Usar o peso das arestas para o caminho");
        chckPeso.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        chckPeso.setBackground(new Color(255, 255, 255));

        JSpinner numOri = new JSpinner();
        numOri.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
        numOri.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        numOri.setBackground(new Color(250, 250, 250));
        numOri.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));

        JSpinner numDest = new JSpinner();
        numDest.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
        numDest.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        numDest.setBackground(new Color(250, 250, 250));
        numDest.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));

        JButton btnNewButton_2 = new GradientButton("Ver o caminho mínimo entre");
        btnNewButton_2.setIcon(new ImageIcon("path/to/path_icon.png"));
        btnNewButton_2.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        btnNewButton_2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    resultFrame.setTitle("\"Ver o caminho mínimo entre\"");
                    ArrayList<Aresta> caminho;
                    String result = "Arestas do caminho:\n";
                    int nOri = Integer.parseInt(numOri.getValue().toString());
                    int nDest = Integer.parseInt(numDest.getValue().toString());
                    Vertice ori = g.vertices().get(nOri), dest = g.vertices().get(nDest);

                    // Se é pra usar os pesos
                    if (chckPeso.isSelected()) {
                        result += " * considerando o peso das arestas\n\n";
                        caminho = alg.caminhoMaisCurto(g, ori, dest);
                    } else {
                        result += " * NÃO considerando o peso das arestas\n\n";
                        caminho = alg.menorCaminho(g, ori, dest);
                    }

                    if (caminho == null) result += "   ** Não há nenhum caminho entre esses 2 vértices **";
                    else {
                        for (Aresta a : caminho)
                            result += "   "+a.origem().id()+" -"+a.peso()+"-> "+a.destino().id()+'\n';

                        result += "\nPeso do caminho percorrido: "+alg.custoDoCaminho(g, caminho, ori, dest);
                    }
                    resultFrame.setTxtResult(result);
                    resultFrame.setVisible(true);

                } catch (Exception err) {
                    errorFrame.setLblErro("Erro ao procurar os vértices.\nCertifique-se de que ambos os vértices digitados pertençam ao\nintervalo do grafo.");
                    errorFrame.setVisible(true);
                }
            }
        });

        JLabel lblNewLabel_2_1 = new JLabel("De:");
        lblNewLabel_2_1.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JLabel lblNewLabel_2_1_1 = new JLabel("Para:");
        lblNewLabel_2_1_1.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JButton btnPrintGrafo = new GradientButton("Visualizar a representação do grafo");
        btnPrintGrafo.setIcon(new ImageIcon("path/to/view_icon.png"));
        btnPrintGrafo.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                resultFrame.setTitle("\"Visualizar a representação do grafo\"");
                String representacao = g.toString();

                representacao += "\n\nO grafo possui "+g.numeroDeVertices()+" vértices e "+g.numeroDeArestas()+" arestas atualmente.";

                resultFrame.setTxtResult(representacao);
                resultFrame.setVisible(true);
            }
        });
        btnPrintGrafo.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JButton btnNewButton_1_2 = new GradientButton("Ver as arestas do grafo e seus tipos");
        btnNewButton_1_2.setIcon(new ImageIcon("path/to/edges_icon.png"));
        btnNewButton_1_2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                resultFrame.setTitle("\"Ver as arestas do grafo e seus tipos\"");

                ArrayList<Aresta> aresAva, aresArv, aresRet, aresCruz;
                aresAva = (ArrayList<Aresta>) alg.arestasDeAvanco(g);
                aresArv = (ArrayList<Aresta>) alg.arestasDeArvore(g);
                aresRet = (ArrayList<Aresta>) alg.arestasDeRetorno(g);
                aresCruz = (ArrayList<Aresta>) alg.arestasDeCruzamento(g);
                String result = "Arestas de árvore:\n";
                for (Aresta a : aresArv)
                    result += "   "+a.origem().id()+" --"+a.peso()+"-> "+a.destino().id()+'\n';

                result += "\n\nArestas de avanço:\n";
                for (Aresta a : aresAva)
                    result += "   "+a.origem().id()+" --"+a.peso()+"-> "+a.destino().id()+'\n';

                result += "\n\nArestas de retorno:\n";
                for (Aresta a : aresRet)
                    result += "   "+a.origem().id()+" --"+a.peso()+"-> "+a.destino().id()+'\n';

                result += "\n\nArestas de cruzamento:\n";
                for (Aresta a : aresCruz)
                    result += "   "+a.origem().id()+" --"+a.peso()+"-> "+a.destino().id()+'\n';

                result += "\n\nO grafo possui "+g.numeroDeArestas()+" arestas atualmente.";

                resultFrame.setTxtResult(result);
                resultFrame.setVisible(true);
            }
        });
        btnNewButton_1_2.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        chckPeso.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JSpinner numPesoAdd = new JSpinner();
        numPesoAdd.setModel(new SpinnerNumberModel(Double.valueOf(0), Double.valueOf(0), null, Double.valueOf(1)));
        numPesoAdd.setEnabled(false);
        numPesoAdd.setBackground(new Color(250, 250, 250));
        numPesoAdd.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));

        JCheckBox chckbxAdicionarUmPeso = new JCheckBox("Adicionar um peso a aresta");
        chckbxAdicionarUmPeso.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (chckbxAdicionarUmPeso.isSelected()) numPesoAdd.setEnabled(true);
                else  numPesoAdd.setEnabled(false);
            }
        });
        chckbxAdicionarUmPeso.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        chckbxAdicionarUmPeso.setBackground(new Color(255, 255, 255));

        JSpinner numOriAdd = new JSpinner();
        numOriAdd.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
        numOriAdd.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        numOriAdd.setBackground(new Color(250, 250, 250));
        numOriAdd.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));

        JSpinner numDestAdd = new JSpinner();
        numDestAdd.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
        numDestAdd.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        numDestAdd.setBackground(new Color(250, 250, 250));
        numDestAdd.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));

        JButton btnNewButton_2_1 = new GradientButton("Adicionar aresta no grafo");
        btnNewButton_2_1.setIcon(new ImageIcon("path/to/add_edge_icon.png"));
        btnNewButton_2_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    resultFrame.setTitle("\"Adicionar aresta no grafo\"");
                    int nOri = (int) numOriAdd.getValue(), nDest = (int) numDestAdd.getValue();
                    Vertice ori = g.vertices().get(nOri), dest = g.vertices().get(nDest);

                    if (chckbxAdicionarUmPeso.isSelected()) g.adicionarAresta(ori, dest, (double)numPesoAdd.getValue());
                    else g.adicionarAresta(ori, dest);

                    String result = "Arestas salvas atualmente:\n\n";
                    for (Aresta a : g.getArrayAres())
                        result += "   "+a.origem().id()+" -"+a.peso()+"-> "+a.destino().id()+'\n';
                    result += "     /\\\n     |\n     |\n  nova aresta";

                    result += "\n\nO grafo possui "+g.numeroDeArestas()+" arestas atualmente.";

                    resultFrame.setTxtResult(result);
                    resultFrame.setVisible(true);

                } catch (Exception err) {
                    errorFrame.setLblErro("Erro ao criar uma aresta nova.\nCertifique-se de que ambos os vértices pertençam ao intervalo do grafo, e\nque o peso digitado é um número válido.");
                    errorFrame.setVisible(true);
                }
            }
        });
        btnNewButton_2_1.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JLabel lblNewLabel_2_1_1_1 = new JLabel("Para:");
        lblNewLabel_2_1_1_1.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JLabel lblNewLabel_2_1_2 = new JLabel("De:");
        lblNewLabel_2_1_2.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JLabel lblNewLabel_2_1_1_1_1 = new JLabel("Peso:");
        lblNewLabel_2_1_1_1_1.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        numPesoAdd.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JButton btnNewButton_2_1_1 = new GradientButton("Adicionar vértice entre");
        btnNewButton_2_1_1.setIcon(new ImageIcon("path/to/add_vertex_icon.png"));
        btnNewButton_2_1_1.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JSpinner numOriAdd_1 = new JSpinner();
        numOriAdd_1.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        numOriAdd_1.setBackground(new Color(250, 250, 250));
        numOriAdd_1.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));

        JLabel lblNewLabel_2_1_2_1 = new JLabel("De:");
        lblNewLabel_2_1_2_1.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JSpinner numVertGrau = new JSpinner();
        numVertGrau.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
        numVertGrau.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        numVertGrau.setBackground(new Color(250, 250, 250));
        numVertGrau.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));

        JButton btnNewButton_2_1_2 = new GradientButton("Ver grau e adjacentes do vértice");
        btnNewButton_2_1_2.setIcon(new ImageIcon("path/to/degree_icon.png"));
        btnNewButton_2_1_2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    resultFrame.setTitle("\"Ver grau e adjacentes do vértice:\"");

                    int nVert = (int)numVertGrau.getValue(), grau;
                    Vertice alvo = g.vertices().get(nVert);

                    grau = g.grauDoVertice(alvo);
                    String result = "O vértice "+nVert+" é do grau "+grau+"\nEle é adjacente a:";

                    if (grau!=0) for (Vertice v : g.adjacentesDe(alvo)) result += "  "+v.id();
                    else result += "  **ninguém**";

                    resultFrame.setTxtResult(result);
                    resultFrame.setVisible(true);

                } catch (Exception err) {
                    errorFrame.setLblErro("Erro ao encontrar o vértice.\nCertifique-se de que o vértice digitado pertença ao intervalo do grafo.");
                    errorFrame.setVisible(true);
                }
            }
        });
        btnNewButton_2_1_2.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JSpinner numOriSet = new JSpinner();
        numOriSet.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
        numOriSet.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        numOriSet.setBackground(new Color(250, 250, 250));
        numOriSet.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));

        JSpinner numPesoSet = new JSpinner();
        numPesoSet.setModel(new SpinnerNumberModel(Double.valueOf(0), Double.valueOf(0), null, Double.valueOf(1)));
        numPesoSet.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        numPesoSet.setBackground(new Color(250, 250, 250));
        numPesoSet.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));

        JSpinner numDestSet = new JSpinner();
        numDestSet.setModel(new SpinnerNumberModel(Integer.valueOf(0), Integer.valueOf(0), null, Integer.valueOf(1)));
        numDestSet.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));
        numDestSet.setBackground(new Color(250, 250, 250));
        numDestSet.setBorder(new CompoundBorder(
                new LineBorder(new Color(200, 200, 200)),
                new EmptyBorder(5, 5, 5, 5)));

        JButton btnNewButton_2_1_3 = new GradientButton("Setar peso da aresta");
        btnNewButton_2_1_3.setIcon(new ImageIcon("path/to/set_weight_icon.png"));
        btnNewButton_2_1_3.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    resultFrame.setTitle("\"Setar peso da aresta\"");
                    int nOri = (int) numOriSet.getValue(), nDest = (int) numDestSet.getValue();
                    double peso = (double) numPesoSet.getValue();
                    Vertice ori = g.vertices().get(nOri), dest = g.vertices().get(nDest);
                    Aresta alvo = g.arestasEntre(ori, dest).get(0);

                    String result = "O peso da aresta foi alterado com sucesso.\n\n  Peso anterior: "+alvo.peso();
                    g.setarPeso(ori, dest, peso);
                    result += "\n  Peso atual: "+alvo.peso();

                    resultFrame.setTxtResult(result);
                    resultFrame.setVisible(true);

                } catch (Exception err) {
                    errorFrame.setLblErro("Erro ao mudar o valor da aresta.\nCertifique-se de que ambos os vértices digitados pertençam ao intervalo do\ngrafo, e que eles possuam pelo menos uma aresta entre si.");
                    errorFrame.setVisible(true);
                }
            }
        });
        btnNewButton_2_1_3.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JLabel lblNewLabel_2_1_2_2 = new JLabel("De:");
        lblNewLabel_2_1_2_2.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JLabel lblNewLabel_2_1_1_1_2 = new JLabel("Para:");
        lblNewLabel_2_1_1_1_2.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JLabel lblNewLabel_2_1_1_1_1_1 = new JLabel("Peso:");
        lblNewLabel_2_1_1_1_1_1.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JLabel lblNewLabel_3 = new JLabel("* Atenção: caso hajam arestas paralelas, só a 1ª salva será afetada.");
        lblNewLabel_3.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JButton btnNewButton_2_1_4 = new GradientButton("Fazer busca em largura");
        btnNewButton_2_1_4.setIcon(new ImageIcon("path/to/bfs_icon.png"));
        btnNewButton_2_1_4.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                resultFrame.setTitle("\"Fazer busca em largura\"");
                ArrayList<Aresta> buscadas = (ArrayList<Aresta>) alg.buscaEmLargura(g);
                String result = "Resultados da busca em largura:\n\nVértices:";

                for (Vertice v : g.vertices()) {
                    result += "   "+v.id()+" - Cor: "+v.getCor()+" - Distancia da origem: "+v.getDist()+ " - Pai do vértice: ";
                    if (v.getPi() != null) result += v.getPi().id();
                    else result += "null";
                    result += '\n';
                }

                result += "\n\nArestas:\n";
                for (Aresta a : buscadas)
                    result += "   "+a.origem().id()+" ---> "+a.destino().id()+'\n';

                resultFrame.setTxtResult(result);
                resultFrame.setVisible(true);
            }
        });
        btnNewButton_2_1_4.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        JButton btnNewButton_2_1_4_1 = new GradientButton("Fazer busca em profundidade");
        btnNewButton_2_1_4_1.setIcon(new ImageIcon("path/to/dfs_icon.png"));
        btnNewButton_2_1_4_1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                resultFrame.setTitle("\"Fazer busca em profundidade\"");
                ArrayList<Aresta> buscadas = (ArrayList<Aresta>) alg.buscaEmProfundidade(g);
                String result = "Resultados da busca em profundidade:\n\nVértices:";

                for (Vertice v : g.vertices()) {
                    result += "   "+v.id()+" - Cor: "+v.getCor()+"  -  Tempo de descoberta: "+v.getD()+ "  -  Tempo de finalização: "+v.getF()+'\n';
                }

                result += "\n\nArestas:\n";
                for (Aresta a : buscadas)
                    result += "   "+a.origem().id()+" ---> "+a.destino().id()+'\n';

                resultFrame.setTxtResult(result);
                resultFrame.setVisible(true);
            }
        });
        btnNewButton_2_1_4_1.setFont(new Font("Helvetica Neue", Font.PLAIN, 12));

        GroupLayout gl_panelOperacoes = new GroupLayout(panelOperacoes);
        gl_panelOperacoes.setHorizontalGroup(
            gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
            .addGroup(gl_panelOperacoes.createSequentialGroup()
                .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                    .addComponent(lblNewLabel_2)
                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(btnPrintGrafo)))
                .addContainerGap(178, Short.MAX_VALUE))
            .addGroup(gl_panelOperacoes.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnNewButton_1)
                .addContainerGap(268, Short.MAX_VALUE))
            .addGroup(gl_panelOperacoes.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnNewButton_1_2)
                .addContainerGap(174, Short.MAX_VALUE))
            .addGroup(gl_panelOperacoes.createSequentialGroup()
                .addContainerGap()
                .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                        .addGap(193)
                        .addComponent(lblNewLabel_2_1_2_1, GroupLayout.PREFERRED_SIZE, 65, GroupLayout.PREFERRED_SIZE))
                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                        .addComponent(btnNewButton_2_1_1, GroupLayout.PREFERRED_SIZE, 187, GroupLayout.PREFERRED_SIZE)
                        .addGap(6)
                        .addComponent(numOriAdd_1, GroupLayout.PREFERRED_SIZE, 48, GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(147, Short.MAX_VALUE))
            .addGroup(gl_panelOperacoes.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnNewButton_2_1_2)
                .addPreferredGap(ComponentPlacement.RELATED)
                .addComponent(numVertGrau, GroupLayout.PREFERRED_SIZE, 48, GroupLayout.PREFERRED_SIZE)
                .addContainerGap(144, Short.MAX_VALUE))
            .addGroup(gl_panelOperacoes.createSequentialGroup()
                .addContainerGap()
                .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                        .addComponent(chckPeso)
                        .addContainerGap())
                    .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                        .addGroup(gl_panelOperacoes.createSequentialGroup()
                            .addComponent(chckbxAdicionarUmPeso, GroupLayout.PREFERRED_SIZE, 251, GroupLayout.PREFERRED_SIZE)
                            .addContainerGap())
                        .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                            .addGroup(gl_panelOperacoes.createSequentialGroup()
                                .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                                        .addGap(193)
                                        .addComponent(lblNewLabel_2_1_2, GroupLayout.PREFERRED_SIZE, 65, GroupLayout.PREFERRED_SIZE)
                                        .addGap(6)
                                        .addComponent(lblNewLabel_2_1_1_1, GroupLayout.PREFERRED_SIZE, 65, GroupLayout.PREFERRED_SIZE))
                                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                                        .addComponent(btnNewButton_2_1, GroupLayout.PREFERRED_SIZE, 187, GroupLayout.PREFERRED_SIZE)
                                        .addGap(6)
                                        .addComponent(numOriAdd, GroupLayout.PREFERRED_SIZE, 48, GroupLayout.PREFERRED_SIZE)
                                        .addGap(23)
                                        .addComponent(numDestAdd, GroupLayout.PREFERRED_SIZE, 48, GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(ComponentPlacement.UNRELATED)
                                .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                                    .addComponent(lblNewLabel_2_1_1_1_1, GroupLayout.PREFERRED_SIZE, 65, GroupLayout.PREFERRED_SIZE)
                                    .addComponent(numPesoAdd, GroupLayout.PREFERRED_SIZE, 48, GroupLayout.PREFERRED_SIZE))
                                .addContainerGap())
                            .addGroup(gl_panelOperacoes.createSequentialGroup()
                                .addComponent(btnNewButton_2, GroupLayout.DEFAULT_SIZE, 196, Short.MAX_VALUE)
                                .addPreferredGap(ComponentPlacement.RELATED)
                                .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                                    .addComponent(lblNewLabel_2_1, GroupLayout.PREFERRED_SIZE, 65, GroupLayout.PREFERRED_SIZE)
                                    .addComponent(numOri, GroupLayout.PREFERRED_SIZE, 48, GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(ComponentPlacement.RELATED)
                                .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                                    .addComponent(numDest, GroupLayout.PREFERRED_SIZE, 48, GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblNewLabel_2_1_1, GroupLayout.PREFERRED_SIZE, 65, GroupLayout.PREFERRED_SIZE))
                                .addGap(76))))))
            .addGroup(gl_panelOperacoes.createSequentialGroup()
                .addContainerGap()
                .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                        .addGap(193)
                        .addComponent(lblNewLabel_2_1_2_2, GroupLayout.PREFERRED_SIZE, 65, GroupLayout.PREFERRED_SIZE)
                        .addGap(6)
                        .addComponent(lblNewLabel_2_1_1_1_2, GroupLayout.PREFERRED_SIZE, 65, GroupLayout.PREFERRED_SIZE)
                        .addGap(10)
                        .addComponent(lblNewLabel_2_1_1_1_1_1, GroupLayout.PREFERRED_SIZE, 65, GroupLayout.PREFERRED_SIZE))
                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                        .addComponent(btnNewButton_2_1_3, GroupLayout.PREFERRED_SIZE, 187, GroupLayout.PREFERRED_SIZE)
                        .addGap(6)
                        .addComponent(numOriSet, GroupLayout.PREFERRED_SIZE, 48, GroupLayout.PREFERRED_SIZE)
                        .addGap(23)
                        .addComponent(numDestSet, GroupLayout.PREFERRED_SIZE, 48, GroupLayout.PREFERRED_SIZE)
                        .addGap(27)
                        .addComponent(numPesoSet, GroupLayout.PREFERRED_SIZE, 48, GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(gl_panelOperacoes.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNewLabel_3)
                .addContainerGap(40, Short.MAX_VALUE))
            .addGroup(gl_panelOperacoes.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnNewButton_2_1_4, GroupLayout.PREFERRED_SIZE, 175, GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(ComponentPlacement.RELATED)
                .addComponent(btnNewButton_2_1_4_1, GroupLayout.DEFAULT_SIZE, 206, Short.MAX_VALUE)
                .addGap(27))
        );
        gl_panelOperacoes.setVerticalGroup(
            gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
            .addGroup(gl_panelOperacoes.createSequentialGroup()
                .addGap(11)
                .addComponent(lblNewLabel_2)
                .addGap(4)
                .addComponent(btnPrintGrafo)
                .addPreferredGap(ComponentPlacement.RELATED)
                .addComponent(btnNewButton_1)
                .addPreferredGap(ComponentPlacement.RELATED)
                .addComponent(btnNewButton_1_2)
                .addGap(11)
                .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.TRAILING)
                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                        .addComponent(lblNewLabel_2_1_1)
                        .addGap(26))
                    .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.BASELINE)
                        .addComponent(btnNewButton_2)
                        .addComponent(numOri, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                        .addComponent(numDest, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                        .addComponent(lblNewLabel_2_1)
                        .addGap(26)))
                .addPreferredGap(ComponentPlacement.RELATED)
                .addComponent(chckPeso)
                .addGap(12)
                .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                        .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                            .addComponent(lblNewLabel_2_1_2)
                            .addComponent(lblNewLabel_2_1_1_1))
                        .addGap(3)
                        .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                            .addComponent(btnNewButton_2_1)
                            .addGroup(gl_panelOperacoes.createSequentialGroup()
                                .addGap(1)
                                .addComponent(numOriAdd, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                            .addGroup(gl_panelOperacoes.createSequentialGroup()
                                .addGap(1)
                                .addComponent(numDestAdd, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))))
                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                        .addComponent(lblNewLabel_2_1_1_1_1)
                        .addGap(4)
                        .addComponent(numPesoAdd, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(ComponentPlacement.RELATED)
                .addComponent(chckbxAdicionarUmPeso)
                .addGap(12)
                .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.BASELINE)
                    .addComponent(btnNewButton_2_1_2)
                    .addComponent(numVertGrau, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(ComponentPlacement.UNRELATED)
                .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                    .addComponent(lblNewLabel_2_1_2_2)
                    .addComponent(lblNewLabel_2_1_1_1_2)
                    .addComponent(lblNewLabel_2_1_1_1_1_1))
                .addGap(3)
                .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                    .addComponent(btnNewButton_2_1_3)
                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                        .addGap(1)
                        .addComponent(numOriSet, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                        .addGap(1)
                        .addComponent(numDestSet, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                        .addGap(1)
                        .addComponent(numPesoSet, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(ComponentPlacement.RELATED)
                .addComponent(lblNewLabel_3)
                .addPreferredGap(ComponentPlacement.RELATED)
                .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.BASELINE)
                    .addComponent(btnNewButton_2_1_4)
                    .addComponent(btnNewButton_2_1_4_1))
                .addGap(676)
                .addComponent(lblNewLabel_2_1_2_1)
                .addGap(3)
                .addGroup(gl_panelOperacoes.createParallelGroup(Alignment.LEADING)
                    .addComponent(btnNewButton_2_1_1)
                    .addGroup(gl_panelOperacoes.createSequentialGroup()
                        .addGap(1)
                        .addComponent(numOriAdd_1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        gl_panelOperacoes.setAutoCreateContainerGaps(true);
        gl_panelOperacoes.setAutoCreateGaps(true);
        panelOperacoes.setLayout(gl_panelOperacoes);

        tabbedPane.addTab("Carregar Grafo", null, panelCarregar, null);
        tabbedPane.addTab("Visualizar Grafo", null, panelVisualizar, null);
        tabbedPane.addTab("Operações", null, panelOperacoes, null);

        GroupLayout gl_contentPane = new GroupLayout(contentPane);
        gl_contentPane.setHorizontalGroup(
            gl_contentPane.createParallelGroup(Alignment.LEADING)
            .addGroup(gl_contentPane.createSequentialGroup()
                .addGap(20)
                .addComponent(tabbedPane, GroupLayout.DEFAULT_SIZE, 740, Short.MAX_VALUE)
                .addContainerGap())
        );
        gl_contentPane.setVerticalGroup(
            gl_contentPane.createParallelGroup(Alignment.LEADING)
            .addGroup(gl_contentPane.createSequentialGroup()
                .addGap(20)
                .addComponent(tabbedPane, GroupLayout.PREFERRED_SIZE, 522, GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        contentPane.setLayout(gl_contentPane);

        // Carregar as informações finais antes de mostrar a tela
        this.tipo = (TipoDeRepresentacao) comboTipo.getSelectedItem();
        this.alg = new Algoritmos();
        try {
            this.g = alg.carregarGrafo(endArq, tipo);
        } catch (Exception e) {
            System.err.println("Loading...");
        }
    }

    // Classe personalizada para botões com gradiente
    class GradientButton extends JButton {
        public GradientButton(String label) {
            super(label);
            setContentAreaFilled(false);
            setFocusPainted(false);
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            GradientPaint gradient = new GradientPaint(0, 0, new Color(255, 0, 0), 0, getHeight(), new Color(150, 0, 0));
            g2.setPaint(gradient);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
            super.paintComponent(g);
            g2.dispose();
        }

        protected void paintBorder(Graphics g) {
            g.setColor(new Color(255, 0, 0));
            g.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
        }

        Shape shape;

        public boolean contains(int x, int y) {
            if (shape == null || !shape.getBounds().equals(getBounds())) {
                shape = new RoundRectangle2D.Float(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);
            }
            return shape.contains(x, y);
        }
    }
}
