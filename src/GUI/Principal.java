/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package GUI;

import java.awt.Color;
import java.awt.MouseInfo;
import java.awt.Point;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;
import Gestiones.*;
import Util.AdminSerializacion;
import java.awt.Image;
import java.awt.Toolkit;

/**
 *
 * @author RojeruSan
 */
public class Principal extends javax.swing.JFrame {
    
    public static frmFacturacionTienda frmFacturacionTienda=new frmFacturacionTienda();
    public static frmFacturaProductosTienda frmFacturaProductos=new frmFacturaProductosTienda();
    
    public static frmFacturacionParque frmFacturacionParque=new frmFacturacionParque();
    public static frmFacturaBoletos frmFacturaBoletos=new frmFacturaBoletos();
    
    public static GestorVisitante gVisitante;
    public static GestorBoleto gBoleto;
    public static GestorPuestoEmpleado gPuestoEmpleado;
    public static GestorEmpleado gEmpleado;
    public static GestorHorarioEmpleado gHorarioEmpleado;
    public static GestorHorarioAtraccion gHorarioAtraccion;
    public static GestorTipoAtraccion gTipoAtraccion;
    public static GestorAtraccion gAtraccion;
    public static GestorTienda gTienda;
    public static GestorProductoTienda gProductoTienda;
    public static GestorFormaPago gFormaPago;
    public static GestorEvento gEvento;
    public static GestorFacturaTienda gFacturaTienda;
    public static GestorFacturaBoleto gFacturaBoleto;

    int x, y;
    /**
     * Creates new form Principal
     */
    
    public Principal() {
        gVisitante=new GestorVisitante();
        gBoleto=new GestorBoleto();
        gPuestoEmpleado= new GestorPuestoEmpleado();
        gEmpleado = new GestorEmpleado();
        gHorarioAtraccion = new GestorHorarioAtraccion();
        gTipoAtraccion = new GestorTipoAtraccion();
        gAtraccion = new GestorAtraccion();
        gTienda = new GestorTienda();
        gProductoTienda = new GestorProductoTienda();
        gFormaPago = new GestorFormaPago();
        gEvento = new GestorEvento();
        gFacturaTienda = new GestorFacturaTienda();
        
        //De-seralizacion
        try{
            if((GestorVisitante)AdminSerializacion.obtener("gVisitante.obj")==null){
                gVisitante=new GestorVisitante();
            }else {
                gVisitante=(GestorVisitante)AdminSerializacion.obtener("gVisitante.obj");     
            }
            if((GestorPuestoEmpleado)AdminSerializacion.obtener("gPuestoEmpleado.obj")==null){
                gPuestoEmpleado=new GestorPuestoEmpleado();
            }else {
                gPuestoEmpleado=(GestorPuestoEmpleado)AdminSerializacion.obtener("gPuestoEmpleado.obj");     
            }
            if((GestorEmpleado)AdminSerializacion.obtener("gEmpleado.obj")==null){
                gEmpleado=new GestorEmpleado();
            }else {
                gEmpleado=(GestorEmpleado)AdminSerializacion.obtener("gEmpleado.obj");     
            }
            if((GestorHorarioEmpleado)AdminSerializacion.obtener("gHorarioEmpleado.obj")==null){
                gHorarioEmpleado=new GestorHorarioEmpleado();
            }else {
                gHorarioEmpleado=(GestorHorarioEmpleado)AdminSerializacion.obtener("gHorarioEmpleado.obj");     
            }
            if((GestorBoleto)AdminSerializacion.obtener("gBoleto.obj")==null){
                gBoleto=new GestorBoleto();
            }else {
                gBoleto=(GestorBoleto)AdminSerializacion.obtener("gBoleto.obj");     
            }
            if((GestorHorarioAtraccion)AdminSerializacion.obtener("gHorarioAtraccion.obj")==null){
                gHorarioAtraccion=new GestorHorarioAtraccion();
            }else {
                gHorarioAtraccion=(GestorHorarioAtraccion)AdminSerializacion.obtener("gHorarioAtraccion.obj");     
            }
            if((GestorTipoAtraccion)AdminSerializacion.obtener("gTipoAtraccion.obj")==null){
                gTipoAtraccion=new GestorTipoAtraccion();
            }else {
                gTipoAtraccion=(GestorTipoAtraccion)AdminSerializacion.obtener("gTipoAtraccion.obj");     
            }
            if((GestorAtraccion)AdminSerializacion.obtener("gAtraccion.obj")==null){
                gAtraccion=new GestorAtraccion();
            }else {
                gAtraccion=(GestorAtraccion)AdminSerializacion.obtener("gAtraccion.obj");     
            }
            if((GestorTienda)AdminSerializacion.obtener("gTienda.obj")==null){
                gTienda=new GestorTienda();
            }else {
                gTienda=(GestorTienda)AdminSerializacion.obtener("gTienda.obj");     
            }
            if((GestorProductoTienda)AdminSerializacion.obtener("gProductoTienda.obj")==null){
                gProductoTienda=new GestorProductoTienda();
            }else {
                gProductoTienda=(GestorProductoTienda)AdminSerializacion.obtener("gProductoTienda.obj");     
            }
            if((GestorFormaPago)AdminSerializacion.obtener("gFormaPago.obj")==null){
                gFormaPago=new GestorFormaPago();
            }else {
                gFormaPago=(GestorFormaPago)AdminSerializacion.obtener("gFormaPago.obj");     
            }
            if((GestorEvento)AdminSerializacion.obtener("gEvento.obj")==null){
                gEvento=new GestorEvento();
            }else {
                gEvento=(GestorEvento)AdminSerializacion.obtener("gEvento.obj");     
            }
            if((GestorFacturaTienda)AdminSerializacion.obtener("gFacturaTienda.obj")==null){
                gFacturaTienda=new GestorFacturaTienda();
            }else {
                gFacturaTienda=(GestorFacturaTienda)AdminSerializacion.obtener("gFacturaTienda.obj");     
            }
            if((GestorFacturaBoleto)AdminSerializacion.obtener("gFacturaBoleto.obj")==null){
                gFacturaBoleto=new GestorFacturaBoleto();
            }else {
                gFacturaBoleto=(GestorFacturaBoleto)AdminSerializacion.obtener("gFacturaBoleto.obj");     
            }
         
        }catch(Exception e){
            System.out.println("Error al deserializar objetos"+e.getMessage());
        }
        
        
        initComponents();
        //this.setExtendedState(MAXIMIZED_BOTH);
        this.setLocationRelativeTo(this);
        this.btnMenuInicio.setSelected(true);
        
        new CambiaPanel(pnlPrincipal, new GUI.frmMenuInicio());
        
        
    }
    
    @Override
    public Image getIconImage (){
            
        Image retValue = Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("ImagenesIconos/LogoCuadradoParaApp.png"));
        
        return retValue;
    } 

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jPanel1 = new javax.swing.JPanel();
        pnlMenu = new javax.swing.JPanel();
        btnMenuInicio = new Util.RSButtonMetro();
        btnMenuGEmpleados = new Util.RSButtonMetro();
        btnMenuGVisitantes = new Util.RSButtonMetro();
        btnMenuGBoletos = new Util.RSButtonMetro();
        btnMenuGAtraccion = new Util.RSButtonMetro();
        logo = new javax.swing.JLabel();
        btnMenuOtrasGestiones = new Util.RSButtonMetro();
        btnMenuMasGestiones = new Util.RSButtonMetro();
        pnlSuperior = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jCTextField1 = new app.bolivia.swing.JCTextField();
        btnCerrar = new javax.swing.JLabel();
        btnMinimizar = new javax.swing.JLabel();
        pnlCentro = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnlPrincipal = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setIconImage(getIconImage());
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(219, 204, 242));
        jPanel1.setMinimumSize(new java.awt.Dimension(1, 0));
        jPanel1.setPreferredSize(new java.awt.Dimension(1170, 649));
        jPanel1.setLayout(new java.awt.GridBagLayout());

        pnlMenu.setBackground(new java.awt.Color(38, 27, 178));
        pnlMenu.setMinimumSize(new java.awt.Dimension(0, 0));
        pnlMenu.setPreferredSize(new java.awt.Dimension(258, 598));

        btnMenuInicio.setBackground(new java.awt.Color(38, 27, 178));
        btnMenuInicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/InicioMenu.png"))); // NOI18N
        btnMenuInicio.setText("INICIO");
        btnMenuInicio.setColorBorde(new javax.swing.border.MatteBorder(null));
        btnMenuInicio.setColorHover(new java.awt.Color(3, 0, 127));
        btnMenuInicio.setColorNormal(new java.awt.Color(38, 27, 178));
        btnMenuInicio.setColorPressed(new java.awt.Color(3, 0, 127));
        btnMenuInicio.setFont(new java.awt.Font("Berlin Sans FB Demi", 0, 16)); // NOI18N
        btnMenuInicio.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnMenuInicio.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnMenuInicio.setIconTextGap(10);
        btnMenuInicio.setMaximumSize(new java.awt.Dimension(113, 40));
        btnMenuInicio.setMinimumSize(new java.awt.Dimension(113, 40));
        btnMenuInicio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnMenuInicioMousePressed(evt);
            }
        });
        btnMenuInicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuInicioActionPerformed(evt);
            }
        });

        btnMenuGEmpleados.setBackground(new java.awt.Color(38, 27, 178));
        btnMenuGEmpleados.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/EmpleadosMenu.png"))); // NOI18N
        btnMenuGEmpleados.setText("GESTIÓN EMPLEADOS");
        btnMenuGEmpleados.setColorHover(new java.awt.Color(3, 0, 127));
        btnMenuGEmpleados.setColorNormal(new java.awt.Color(38, 27, 178));
        btnMenuGEmpleados.setColorPressed(new java.awt.Color(3, 0, 127));
        btnMenuGEmpleados.setFont(new java.awt.Font("Berlin Sans FB Demi", 0, 16)); // NOI18N
        btnMenuGEmpleados.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnMenuGEmpleados.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnMenuGEmpleados.setIconTextGap(12);
        btnMenuGEmpleados.setMaximumSize(new java.awt.Dimension(109, 50));
        btnMenuGEmpleados.setMinimumSize(new java.awt.Dimension(109, 50));
        btnMenuGEmpleados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnMenuGEmpleadosMousePressed(evt);
            }
        });
        btnMenuGEmpleados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuGEmpleadosActionPerformed(evt);
            }
        });

        btnMenuGVisitantes.setBackground(new java.awt.Color(38, 27, 178));
        btnMenuGVisitantes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/ClientesMenu.png"))); // NOI18N
        btnMenuGVisitantes.setText("GESTIÓN VISITANTES");
        btnMenuGVisitantes.setColorHover(new java.awt.Color(3, 0, 127));
        btnMenuGVisitantes.setColorNormal(new java.awt.Color(38, 27, 178));
        btnMenuGVisitantes.setColorPressed(new java.awt.Color(3, 0, 127));
        btnMenuGVisitantes.setFont(new java.awt.Font("Berlin Sans FB Demi", 0, 16)); // NOI18N
        btnMenuGVisitantes.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnMenuGVisitantes.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnMenuGVisitantes.setIconTextGap(10);
        btnMenuGVisitantes.setMaximumSize(new java.awt.Dimension(160, 39));
        btnMenuGVisitantes.setMinimumSize(new java.awt.Dimension(160, 39));
        btnMenuGVisitantes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnMenuGVisitantesMousePressed(evt);
            }
        });
        btnMenuGVisitantes.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuGVisitantesActionPerformed(evt);
            }
        });

        btnMenuGBoletos.setBackground(new java.awt.Color(38, 27, 178));
        btnMenuGBoletos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/BoletoMenu.png"))); // NOI18N
        btnMenuGBoletos.setText("GESTIÓN BOLETOS");
        btnMenuGBoletos.setColorHover(new java.awt.Color(3, 0, 127));
        btnMenuGBoletos.setColorNormal(new java.awt.Color(38, 27, 178));
        btnMenuGBoletos.setColorPressed(new java.awt.Color(3, 0, 127));
        btnMenuGBoletos.setFont(new java.awt.Font("Berlin Sans FB Demi", 0, 16)); // NOI18N
        btnMenuGBoletos.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnMenuGBoletos.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnMenuGBoletos.setIconTextGap(13);
        btnMenuGBoletos.setMaximumSize(new java.awt.Dimension(133, 40));
        btnMenuGBoletos.setMinimumSize(new java.awt.Dimension(133, 40));
        btnMenuGBoletos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnMenuGBoletosMousePressed(evt);
            }
        });
        btnMenuGBoletos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuGBoletosActionPerformed(evt);
            }
        });

        btnMenuGAtraccion.setBackground(new java.awt.Color(38, 27, 178));
        btnMenuGAtraccion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/AtraccionMenu.png"))); // NOI18N
        btnMenuGAtraccion.setText("GESTIÓN ATRACCIÓN");
        btnMenuGAtraccion.setColorHover(new java.awt.Color(3, 0, 127));
        btnMenuGAtraccion.setColorNormal(new java.awt.Color(38, 27, 178));
        btnMenuGAtraccion.setColorPressed(new java.awt.Color(3, 0, 127));
        btnMenuGAtraccion.setFont(new java.awt.Font("Berlin Sans FB Demi", 0, 16)); // NOI18N
        btnMenuGAtraccion.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnMenuGAtraccion.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnMenuGAtraccion.setIconTextGap(12);
        btnMenuGAtraccion.setMaximumSize(new java.awt.Dimension(153, 40));
        btnMenuGAtraccion.setMinimumSize(new java.awt.Dimension(153, 40));
        btnMenuGAtraccion.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnMenuGAtraccionMousePressed(evt);
            }
        });
        btnMenuGAtraccion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuGAtraccionActionPerformed(evt);
            }
        });

        logo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/LogoFinalCentrado-02.png"))); // NOI18N
        logo.setVerifyInputWhenFocusTarget(false);

        btnMenuOtrasGestiones.setBackground(new java.awt.Color(38, 27, 178));
        btnMenuOtrasGestiones.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/OtrasGestionesMenu.png"))); // NOI18N
        btnMenuOtrasGestiones.setText("OTRAS GESTIONES");
        btnMenuOtrasGestiones.setColorHover(new java.awt.Color(3, 0, 127));
        btnMenuOtrasGestiones.setColorNormal(new java.awt.Color(38, 27, 178));
        btnMenuOtrasGestiones.setColorPressed(new java.awt.Color(3, 0, 127));
        btnMenuOtrasGestiones.setFont(new java.awt.Font("Berlin Sans FB Demi", 0, 16)); // NOI18N
        btnMenuOtrasGestiones.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnMenuOtrasGestiones.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnMenuOtrasGestiones.setIconTextGap(13);
        btnMenuOtrasGestiones.setMaximumSize(new java.awt.Dimension(133, 40));
        btnMenuOtrasGestiones.setMinimumSize(new java.awt.Dimension(133, 40));
        btnMenuOtrasGestiones.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnMenuOtrasGestionesMousePressed(evt);
            }
        });
        btnMenuOtrasGestiones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuOtrasGestionesActionPerformed(evt);
            }
        });

        btnMenuMasGestiones.setBackground(new java.awt.Color(38, 27, 178));
        btnMenuMasGestiones.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/MasGestionesMenu.png"))); // NOI18N
        btnMenuMasGestiones.setText("MÁS GESTIONES");
        btnMenuMasGestiones.setColorHover(new java.awt.Color(3, 0, 127));
        btnMenuMasGestiones.setColorNormal(new java.awt.Color(38, 27, 178));
        btnMenuMasGestiones.setColorPressed(new java.awt.Color(3, 0, 127));
        btnMenuMasGestiones.setFont(new java.awt.Font("Berlin Sans FB Demi", 0, 16)); // NOI18N
        btnMenuMasGestiones.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnMenuMasGestiones.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnMenuMasGestiones.setIconTextGap(13);
        btnMenuMasGestiones.setMaximumSize(new java.awt.Dimension(133, 40));
        btnMenuMasGestiones.setMinimumSize(new java.awt.Dimension(133, 40));
        btnMenuMasGestiones.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                btnMenuMasGestionesMousePressed(evt);
            }
        });
        btnMenuMasGestiones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMenuMasGestionesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlMenuLayout = new javax.swing.GroupLayout(pnlMenu);
        pnlMenu.setLayout(pnlMenuLayout);
        pnlMenuLayout.setHorizontalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(logo, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnMenuInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnMenuGVisitantes, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnMenuGEmpleados, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnMenuGAtraccion, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnMenuGBoletos, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnMenuOtrasGestiones, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(btnMenuMasGestiones, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        pnlMenuLayout.setVerticalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(logo)
                .addGap(18, 18, 18)
                .addComponent(btnMenuInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(btnMenuGVisitantes, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(btnMenuGEmpleados, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(btnMenuGAtraccion, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(btnMenuGBoletos, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(btnMenuOtrasGestiones, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(btnMenuMasGestiones, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.VERTICAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.WEST;
        gridBagConstraints.weightx = -0.5;
        gridBagConstraints.weighty = 8.3;
        gridBagConstraints.insets = new java.awt.Insets(0, 0, 0, 1);
        jPanel1.add(pnlMenu, gridBagConstraints);

        pnlSuperior.setBackground(new java.awt.Color(255, 255, 255));
        pnlSuperior.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        pnlSuperior.setPreferredSize(new java.awt.Dimension(1170, 51));
        pnlSuperior.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                pnlSuperiorMouseDragged(evt);
            }
        });
        pnlSuperior.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                pnlSuperiorMousePressed(evt);
            }
        });

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/Menu Azul-02.png"))); // NOI18N
        jButton1.setBorder(null);
        jButton1.setContentAreaFilled(false);
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Dashboard - RojeruSan");

        jCTextField1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 2, 0, new java.awt.Color(255, 255, 255)));
        jCTextField1.setForeground(new java.awt.Color(38, 27, 178));
        jCTextField1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jCTextField1.setPhColor(new java.awt.Color(38, 27, 178));
        jCTextField1.setPlaceholder("SEARCH");
        jCTextField1.setSelectionColor(new java.awt.Color(38, 27, 178));
        jCTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCTextField1ActionPerformed(evt);
            }
        });

        btnCerrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/cerrarAzul.png"))); // NOI18N
        btnCerrar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCerrar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnCerrarMouseClicked(evt);
            }
        });

        btnMinimizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/ImagenesIconos/minimizarAzul.png"))); // NOI18N
        btnMinimizar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnMinimizar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnMinimizarMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout pnlSuperiorLayout = new javax.swing.GroupLayout(pnlSuperior);
        pnlSuperior.setLayout(pnlSuperiorLayout);
        pnlSuperiorLayout.setHorizontalGroup(
            pnlSuperiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSuperiorLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jButton1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 561, Short.MAX_VALUE)
                .addComponent(jCTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(btnMinimizar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCerrar)
                .addContainerGap())
        );
        pnlSuperiorLayout.setVerticalGroup(
            pnlSuperiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlSuperiorLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlSuperiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnMinimizar)
                    .addComponent(btnCerrar)
                    .addGroup(pnlSuperiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jCTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.PAGE_START;
        gridBagConstraints.weightx = 0.2;
        jPanel1.add(pnlSuperior, gridBagConstraints);

        pnlCentro.setBackground(new java.awt.Color(219, 204, 242));
        pnlCentro.setPreferredSize(new java.awt.Dimension(911, 598));

        jScrollPane1.setBorder(null);

        pnlPrincipal.setBackground(new java.awt.Color(219, 204, 242));
        pnlPrincipal.setPreferredSize(new java.awt.Dimension(911, 598));
        pnlPrincipal.setLayout(new javax.swing.BoxLayout(pnlPrincipal, javax.swing.BoxLayout.LINE_AXIS));
        jScrollPane1.setViewportView(pnlPrincipal);

        javax.swing.GroupLayout pnlCentroLayout = new javax.swing.GroupLayout(pnlCentro);
        pnlCentro.setLayout(pnlCentroLayout);
        pnlCentroLayout.setHorizontalGroup(
            pnlCentroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
        );
        pnlCentroLayout.setVerticalGroup(
            pnlCentroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1)
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.weightx = 0.4;
        gridBagConstraints.weighty = 0.1;
        jPanel1.add(pnlCentro, gridBagConstraints);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        int posicion = pnlMenu.getX();
        if(posicion > -1){
            Animacion.Animacion.mover_izquierda(0, -264, 2, 2, pnlMenu);
        }else{
            Animacion.Animacion.mover_derecha(-264, 0, 2, 2, pnlMenu);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void pnlSuperiorMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlSuperiorMousePressed
        x = evt.getX();
        y = evt.getY();
    }//GEN-LAST:event_pnlSuperiorMousePressed

    private void pnlSuperiorMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_pnlSuperiorMouseDragged
        Point mueve = MouseInfo.getPointerInfo().getLocation();
        this.setLocation(mueve.x - x, mueve.y - y);
    }//GEN-LAST:event_pnlSuperiorMouseDragged

    private void jCTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jCTextField1ActionPerformed

    private void btnMenuGAtraccionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuGAtraccionActionPerformed
        new CambiaPanel(pnlPrincipal, new GUI.frmAtraccion());
        if(this.btnMenuGAtraccion.isSelected()){
            this.btnMenuInicio.setColorNormal(new Color(38,27,178));
            this.btnMenuInicio.setColorHover(new Color(3,0,127));
            this.btnMenuInicio.setColorPressed(new Color(3,0,127));

            this.btnMenuGVisitantes.setColorNormal(new Color(38,27,178));
            this.btnMenuGVisitantes.setColorHover(new Color(3,0,127));
            this.btnMenuGVisitantes.setColorPressed(new Color(3,0,127));

            this.btnMenuGEmpleados.setColorNormal(new Color(38,27,178));
            this.btnMenuGEmpleados.setColorHover(new Color(3,0,127));
            this.btnMenuGEmpleados.setColorPressed(new Color(3,0,127));

            this.btnMenuGAtraccion.setColorNormal(new Color(3,0,127));
            this.btnMenuGAtraccion.setColorHover(new Color(3,0,127));
            this.btnMenuGAtraccion.setColorPressed(new Color(3,0,127));

            this.btnMenuGBoletos.setColorNormal(new Color(38,27,178));
            this.btnMenuGBoletos.setColorHover(new Color(3,0,127));
            this.btnMenuGBoletos.setColorPressed(new Color(3,0,127));
            
            this.btnMenuOtrasGestiones.setColorNormal(new Color(38, 27, 178));
            this.btnMenuOtrasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuOtrasGestiones.setColorPressed(new Color(3,0,127));
           
            this.btnMenuMasGestiones.setColorNormal(new Color(38, 27, 178));
            this.btnMenuMasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuMasGestiones.setColorPressed(new Color(3,0,127));
        }else{
            this.btnMenuGAtraccion.setColorNormal(new Color(38,27,178));
            this.btnMenuGAtraccion.setColorHover(new Color(3,0,127));
            this.btnMenuGAtraccion.setColorPressed(new Color(3,0,127));
        }
    }//GEN-LAST:event_btnMenuGAtraccionActionPerformed

    private void btnMenuGAtraccionMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMenuGAtraccionMousePressed
        this.btnMenuInicio.setSelected(false);
        this.btnMenuGVisitantes.setSelected(false);
        this.btnMenuGEmpleados.setSelected(false);
        this.btnMenuGAtraccion.setSelected(true);
        this.btnMenuGBoletos.setSelected(false);
        this.btnMenuOtrasGestiones.setSelected(false);
        this.btnMenuMasGestiones.setSelected(false);
    }//GEN-LAST:event_btnMenuGAtraccionMousePressed

    private void btnMenuGVisitantesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuGVisitantesActionPerformed
        new CambiaPanel(pnlPrincipal, new GUI.frmVisitante());
        if(this.btnMenuGVisitantes.isSelected()){
            this.btnMenuGVisitantes.setColorNormal(new Color(3,0,127));
            this.btnMenuGVisitantes.setColorHover(new Color(3,0,127));
            this.btnMenuGVisitantes.setColorPressed(new Color(3,0,127));

            this.btnMenuInicio.setColorNormal(new Color(38,27,178));
            this.btnMenuInicio.setColorHover(new Color(3,0,127));
            this.btnMenuInicio.setColorPressed(new Color(3,0,127));

            this.btnMenuGEmpleados.setColorNormal(new Color(38,27,178));
            this.btnMenuGEmpleados.setColorHover(new Color(3,0,127));
            this.btnMenuGEmpleados.setColorPressed(new Color(3,0,127));

            this.btnMenuGAtraccion.setColorNormal(new Color(38,27,178));
            this.btnMenuGAtraccion.setColorHover(new Color(3,0,127));
            this.btnMenuGAtraccion.setColorPressed(new Color(3,0,127));

            this.btnMenuGBoletos.setColorNormal(new Color(38,27,178));
            this.btnMenuGBoletos.setColorHover(new Color(3,0,127));
            this.btnMenuGBoletos.setColorPressed(new Color(3,0,127));
            
            this.btnMenuOtrasGestiones.setColorNormal(new Color(38, 27, 178));
            this.btnMenuOtrasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuOtrasGestiones.setColorPressed(new Color(3,0,127));
           
            this.btnMenuMasGestiones.setColorNormal(new Color(38, 27, 178));
            this.btnMenuMasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuMasGestiones.setColorPressed(new Color(3,0,127));

        }else{
            this.btnMenuGVisitantes.setColorNormal(new Color(38,27,178));
            this.btnMenuGVisitantes.setColorHover(new Color(3,0,127));
            this.btnMenuGVisitantes.setColorPressed(new Color(3,0,127));
        }
    }//GEN-LAST:event_btnMenuGVisitantesActionPerformed

    private void btnMenuGVisitantesMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMenuGVisitantesMousePressed
        this.btnMenuInicio.setSelected(false);
        this.btnMenuGVisitantes.setSelected(true);
        this.btnMenuGEmpleados.setSelected(false);
        this.btnMenuGAtraccion.setSelected(false);
        this.btnMenuGBoletos.setSelected(false);
        this.btnMenuOtrasGestiones.setSelected(false);
        this.btnMenuMasGestiones.setSelected(false);
    }//GEN-LAST:event_btnMenuGVisitantesMousePressed

    private void btnMenuGEmpleadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuGEmpleadosActionPerformed
        new CambiaPanel(pnlPrincipal, new GUI.frmEmpleados());
        if(this.btnMenuGEmpleados.isSelected()){
            this.btnMenuGEmpleados.setColorNormal(new Color(3,0,127));
            this.btnMenuGEmpleados.setColorHover(new Color(3,0,127));
            this.btnMenuGEmpleados.setColorPressed(new Color(3,0,127));

            this.btnMenuInicio.setColorNormal(new Color(38,27,178));
            this.btnMenuInicio.setColorHover(new Color(3,0,127));
            this.btnMenuInicio.setColorPressed(new Color(3,0,127));

            this.btnMenuGVisitantes.setColorNormal(new Color(38,27,178));
            this.btnMenuGVisitantes.setColorHover(new Color(3,0,127));
            this.btnMenuGVisitantes.setColorPressed(new Color(3,0,127));

            this.btnMenuGAtraccion.setColorNormal(new Color(38,27,178));
            this.btnMenuGAtraccion.setColorHover(new Color(3,0,127));
            this.btnMenuGAtraccion.setColorPressed(new Color(3,0,127));

            this.btnMenuGBoletos.setColorNormal(new Color(38,27,178));
            this.btnMenuGBoletos.setColorHover(new Color(3,0,127));
            this.btnMenuGBoletos.setColorPressed(new Color(3,0,127));
            
            this.btnMenuOtrasGestiones.setColorNormal(new Color(38, 27, 178));
            this.btnMenuOtrasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuOtrasGestiones.setColorPressed(new Color(3,0,127));
           
            this.btnMenuMasGestiones.setColorNormal(new Color(38, 27, 178));
            this.btnMenuMasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuMasGestiones.setColorPressed(new Color(3,0,127));
        }else{
            this.btnMenuGEmpleados.setColorNormal(new Color(38,27,178));
            this.btnMenuGEmpleados.setColorHover(new Color(3,0,127));
            this.btnMenuGEmpleados.setColorPressed(new Color(3,0,127));
        }
    }//GEN-LAST:event_btnMenuGEmpleadosActionPerformed

    private void btnMenuGEmpleadosMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMenuGEmpleadosMousePressed
        this.btnMenuInicio.setSelected(false);
        this.btnMenuGVisitantes.setSelected(false);
        this.btnMenuGEmpleados.setSelected(true);
        this.btnMenuGAtraccion.setSelected(false);
        this.btnMenuGBoletos.setSelected(false);
        this.btnMenuOtrasGestiones.setSelected(false);
        this.btnMenuMasGestiones.setSelected(false);
    }//GEN-LAST:event_btnMenuGEmpleadosMousePressed

    private void btnMenuInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuInicioActionPerformed
        new CambiaPanel(pnlPrincipal, new GUI.frmMenuInicio());
        if(this.btnMenuInicio.isSelected()){
            this.btnMenuInicio.setColorNormal(new Color(3,0,127));
            this.btnMenuInicio.setColorHover(new Color(3,0,127));
            this.btnMenuInicio.setColorPressed(new Color(3,0,127));

            this.btnMenuGVisitantes.setColorNormal(new Color(38,27,178));
            this.btnMenuGVisitantes.setColorHover(new Color(3,0,127));
            this.btnMenuGVisitantes.setColorPressed(new Color(3,0,127));

            this.btnMenuGEmpleados.setColorNormal(new Color(38,27,178));
            this.btnMenuGEmpleados.setColorHover(new Color(3,0,127));
            this.btnMenuGEmpleados.setColorPressed(new Color(3,0,127));

            this.btnMenuGAtraccion.setColorNormal(new Color(38,27,178));
            this.btnMenuGAtraccion.setColorHover(new Color(3,0,127));
            this.btnMenuGAtraccion.setColorPressed(new Color(3,0,127));

            this.btnMenuGBoletos.setColorNormal(new Color(38,27,178));
            this.btnMenuGBoletos.setColorHover(new Color(3,0,127));
            this.btnMenuGBoletos.setColorPressed(new Color(3,0,127));
            
            this.btnMenuOtrasGestiones.setColorNormal(new Color(38, 27, 178));
            this.btnMenuOtrasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuOtrasGestiones.setColorPressed(new Color(3,0,127));
           
            this.btnMenuMasGestiones.setColorNormal(new Color(38, 27, 178));
            this.btnMenuMasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuMasGestiones.setColorPressed(new Color(3,0,127));
            
            
        }else{
            this.btnMenuInicio.setColorNormal(new Color(38,27,178));
            this.btnMenuInicio.setColorHover(new Color(3,0,127));
            this.btnMenuInicio.setColorPressed(new Color(3,0,127));
        }
    }//GEN-LAST:event_btnMenuInicioActionPerformed

    private void btnMenuInicioMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMenuInicioMousePressed
        this.btnMenuInicio.setSelected(true);
        this.btnMenuGVisitantes.setSelected(false);
        this.btnMenuGEmpleados.setSelected(false);
        this.btnMenuGAtraccion.setSelected(false);
        this.btnMenuGBoletos.setSelected(false);
        this.btnMenuOtrasGestiones.setSelected(false);
        this.btnMenuMasGestiones.setSelected(false);
    }//GEN-LAST:event_btnMenuInicioMousePressed

    private void btnCerrarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnCerrarMouseClicked
        System.exit(0);
    }//GEN-LAST:event_btnCerrarMouseClicked

    private void btnMinimizarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMinimizarMouseClicked
        this.setExtendedState(ICONIFIED);
    }//GEN-LAST:event_btnMinimizarMouseClicked

    private void btnMenuGBoletosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuGBoletosActionPerformed
        new CambiaPanel(pnlPrincipal, new GUI.frmBoletos());
        if(this.btnMenuGBoletos.isSelected()){
            this.btnMenuGBoletos.setColorNormal(new Color(3,0,127));
            this.btnMenuGBoletos.setColorHover(new Color(3,0,127));
            this.btnMenuGBoletos.setColorPressed(new Color(3,0,127));
            
            this.btnMenuInicio.setColorNormal(new Color(38,27,178));
            this.btnMenuInicio.setColorHover(new Color(3,0,127));
            this.btnMenuInicio.setColorPressed(new Color(3,0,127));

            this.btnMenuGVisitantes.setColorNormal(new Color(38,27,178));
            this.btnMenuGVisitantes.setColorHover(new Color(3,0,127));
            this.btnMenuGVisitantes.setColorPressed(new Color(3,0,127));

            this.btnMenuGEmpleados.setColorNormal(new Color(38,27,178));
            this.btnMenuGEmpleados.setColorHover(new Color(3,0,127));
            this.btnMenuGEmpleados.setColorPressed(new Color(3,0,127));

            this.btnMenuGAtraccion.setColorNormal(new Color(38,27,178));
            this.btnMenuGAtraccion.setColorHover(new Color(3,0,127));
            this.btnMenuGAtraccion.setColorPressed(new Color(3,0,127));
            
            this.btnMenuOtrasGestiones.setColorNormal(new Color(38, 27, 178));
            this.btnMenuOtrasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuOtrasGestiones.setColorPressed(new Color(3,0,127));
           
            this.btnMenuMasGestiones.setColorNormal(new Color(38, 27, 178));
            this.btnMenuMasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuMasGestiones.setColorPressed(new Color(3,0,127));

        }else{
            this.btnMenuGBoletos.setColorNormal(new Color(38,27,178));
            this.btnMenuGBoletos.setColorHover(new Color(3,0,127));
            this.btnMenuGBoletos.setColorPressed(new Color(3,0,127));
        }
    }//GEN-LAST:event_btnMenuGBoletosActionPerformed

    private void btnMenuGBoletosMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMenuGBoletosMousePressed
        this.btnMenuInicio.setSelected(false);
        this.btnMenuGVisitantes.setSelected(false);
        this.btnMenuGEmpleados.setSelected(false);
        this.btnMenuGAtraccion.setSelected(false);
        this.btnMenuGBoletos.setSelected(true);
    }//GEN-LAST:event_btnMenuGBoletosMousePressed

    private void btnMenuOtrasGestionesMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMenuOtrasGestionesMousePressed
        this.btnMenuOtrasGestiones.setSelected(true);
        this.btnMenuInicio.setSelected(false);
        this.btnMenuGVisitantes.setSelected(false);
        this.btnMenuGEmpleados.setSelected(false);
        this.btnMenuGAtraccion.setSelected(false);
        this.btnMenuGBoletos.setSelected(false);
        this.btnMenuMasGestiones.setSelected(false);
    }//GEN-LAST:event_btnMenuOtrasGestionesMousePressed

    private void btnMenuOtrasGestionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuOtrasGestionesActionPerformed
        new CambiaPanel(pnlPrincipal, new GUI.frmOtrasGestiones());
        if(this.btnMenuOtrasGestiones.isSelected()){
            this.btnMenuOtrasGestiones.setColorNormal(new Color(3,0,127));
            this.btnMenuOtrasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuOtrasGestiones.setColorPressed(new Color(3,0,127));
            
            this.btnMenuInicio.setColorNormal(new Color(38,27,178));
            this.btnMenuInicio.setColorHover(new Color(3,0,127));
            this.btnMenuInicio.setColorPressed(new Color(3,0,127));

            this.btnMenuGVisitantes.setColorNormal(new Color(38,27,178));
            this.btnMenuGVisitantes.setColorHover(new Color(3,0,127));
            this.btnMenuGVisitantes.setColorPressed(new Color(3,0,127));

            this.btnMenuGEmpleados.setColorNormal(new Color(38,27,178));
            this.btnMenuGEmpleados.setColorHover(new Color(3,0,127));
            this.btnMenuGEmpleados.setColorPressed(new Color(3,0,127));

            this.btnMenuGAtraccion.setColorNormal(new Color(38,27,178));
            this.btnMenuGAtraccion.setColorHover(new Color(3,0,127));
            this.btnMenuGAtraccion.setColorPressed(new Color(3,0,127));

            this.btnMenuGBoletos.setColorNormal(new Color(38,27,178));
            this.btnMenuGBoletos.setColorHover(new Color(3,0,127));
            this.btnMenuGBoletos.setColorPressed(new Color(3,0,127));
           
            this.btnMenuMasGestiones.setColorNormal(new Color(38, 27, 178));
            this.btnMenuMasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuMasGestiones.setColorPressed(new Color(3,0,127));

        }else{
            this.btnMenuOtrasGestiones.setColorNormal(new Color(38,27,178));
            this.btnMenuOtrasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuOtrasGestiones.setColorPressed(new Color(3,0,127));
        }
    }//GEN-LAST:event_btnMenuOtrasGestionesActionPerformed

    private void btnMenuMasGestionesMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnMenuMasGestionesMousePressed
        this.btnMenuMasGestiones.setSelected(true);
        this.btnMenuInicio.setSelected(false);
        this.btnMenuGVisitantes.setSelected(false);
        this.btnMenuGEmpleados.setSelected(false);
        this.btnMenuGAtraccion.setSelected(false);
        this.btnMenuGBoletos.setSelected(false);
        this.btnMenuOtrasGestiones.setSelected(false);
    }//GEN-LAST:event_btnMenuMasGestionesMousePressed

    private void btnMenuMasGestionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuMasGestionesActionPerformed
        new CambiaPanel(pnlPrincipal, new GUI.frmMasGestiones());
        if(this.btnMenuMasGestiones.isSelected()){
            this.btnMenuMasGestiones.setColorNormal(new Color(3,0,127));
            this.btnMenuMasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuMasGestiones.setColorPressed(new Color(3,0,127));
            
            this.btnMenuInicio.setColorNormal(new Color(38,27,178));
            this.btnMenuInicio.setColorHover(new Color(3,0,127));
            this.btnMenuInicio.setColorPressed(new Color(3,0,127));

            this.btnMenuGVisitantes.setColorNormal(new Color(38,27,178));
            this.btnMenuGVisitantes.setColorHover(new Color(3,0,127));
            this.btnMenuGVisitantes.setColorPressed(new Color(3,0,127));

            this.btnMenuGEmpleados.setColorNormal(new Color(38,27,178));
            this.btnMenuGEmpleados.setColorHover(new Color(3,0,127));
            this.btnMenuGEmpleados.setColorPressed(new Color(3,0,127));

            this.btnMenuGAtraccion.setColorNormal(new Color(38,27,178));
            this.btnMenuGAtraccion.setColorHover(new Color(3,0,127));
            this.btnMenuGAtraccion.setColorPressed(new Color(3,0,127));

            this.btnMenuGBoletos.setColorNormal(new Color(38,27,178));
            this.btnMenuGBoletos.setColorHover(new Color(3,0,127));
            this.btnMenuGBoletos.setColorPressed(new Color(3,0,127));
           
            this.btnMenuOtrasGestiones.setColorNormal(new Color(38, 27, 178));
            this.btnMenuOtrasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuOtrasGestiones.setColorPressed(new Color(3,0,127));

        }else{
            this.btnMenuMasGestiones.setColorNormal(new Color(38,27,178));
            this.btnMenuMasGestiones.setColorHover(new Color(3,0,127));
            this.btnMenuMasGestiones.setColorPressed(new Color(3,0,127));
        }
    }//GEN-LAST:event_btnMenuMasGestionesActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Principal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                    new Principal().setVisible(true);
                } catch (ClassNotFoundException | InstantiationException | IllegalAccessException | UnsupportedLookAndFeelException ex) {
                    Logger.getLogger(Principal.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel btnCerrar;
    private Util.RSButtonMetro btnMenuGAtraccion;
    private Util.RSButtonMetro btnMenuGBoletos;
    private Util.RSButtonMetro btnMenuGEmpleados;
    private Util.RSButtonMetro btnMenuGVisitantes;
    private Util.RSButtonMetro btnMenuInicio;
    private Util.RSButtonMetro btnMenuMasGestiones;
    private Util.RSButtonMetro btnMenuOtrasGestiones;
    private javax.swing.JLabel btnMinimizar;
    private javax.swing.JButton jButton1;
    private app.bolivia.swing.JCTextField jCTextField1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel logo;
    private javax.swing.JPanel pnlCentro;
    private javax.swing.JPanel pnlMenu;
    public static javax.swing.JPanel pnlPrincipal;
    private javax.swing.JPanel pnlSuperior;
    // End of variables declaration//GEN-END:variables
}
