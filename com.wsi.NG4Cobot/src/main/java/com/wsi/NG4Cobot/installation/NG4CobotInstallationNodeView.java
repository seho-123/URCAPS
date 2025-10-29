package com.wsi.NG4Cobot.installation;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.DecimalFormat;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import com.ur.urcap.api.contribution.ContributionProvider;
import com.ur.urcap.api.contribution.InstallationNodeContribution;
import com.ur.urcap.api.contribution.installation.swing.SwingInstallationNodeView;
import com.ur.urcap.api.domain.userinteraction.keyboard.KeyboardNumberInput;
import com.ur.urcap.api.domain.userinteraction.keyboard.KeyboardTextInput;
import com.wsi.NG4Cobot.installation.*;
import com.wsi.NG4Cobot.program.NG4CobotProgramNodeContribution;
import com.wsi.NG4Cobot.program.NG4data;

public class NG4CobotInstallationNodeView implements SwingInstallationNodeView<NG4CobotinstallationNodeContribution>{

	private static final int MAXIMUM_FRACTION_DIGITS = 8;
	

	private final Style style;
	private JTextField positiveDouble = new JTextField();
	private JTextField speedDouble = new JTextField();
	private JTextField posDouble = new JTextField();
//	private JTextField text = new JTextField();
	private JTextField startpoint = new JTextField();
	private JTextField endpoint = new JTextField();
	//private JLabel unit; 
	private JTextArea logTextArea = new JTextArea(); 
	//private JTextField SPD;
	//private JTextField updateposition = new JTextField();
	//private JTextField receivedData = new JTextField();
	//private JTextField pos = new JTextField();
	public NG4CobotInstallationNodeView(Style style  ) {
		this.style = style;
		
	}
	
	public void setPositiveDouble(Double value) {
		DecimalFormat df = new DecimalFormat("#");
		df.setMaximumFractionDigits(MAXIMUM_FRACTION_DIGITS);
		String stringValue = df.format((double) value);
		positiveDouble.setText(stringValue);

	}
	
	public void setSpeedDouble(Double value) {
		DecimalFormat df = new DecimalFormat("#");
		df.setMaximumFractionDigits(MAXIMUM_FRACTION_DIGITS);
		String spdstringValue = df.format((double) value);
		speedDouble.setText(spdstringValue);
	}
	
	public void setposDouble(Double value) {
		DecimalFormat df = new DecimalFormat("#");
		df.setMaximumFractionDigits(MAXIMUM_FRACTION_DIGITS);
		String posstringValue = df.format((double) value);
		posDouble.setText(posstringValue);
	}
	
	//public void setText(String value) {
	//text.setText(value);
	//}

	@Override
	public void buildUI(JPanel panel, NG4CobotinstallationNodeContribution contribution) {
		
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		
		positiveDouble.setHorizontalAlignment(JTextField.RIGHT);
		speedDouble.setHorizontalAlignment(JTextField.RIGHT);
		posDouble.setHorizontalAlignment(JTextField.RIGHT);
		//pos.setHorizontalAlignment(JTextField.LEFT);
		//contribution.updateposition();
		//contribution.updatespeed();
		
		panel.add(createVerticalSpacing());
		Box showData1 = showData1(contribution);
		panel.add(showData1);
		
		panel.add(createVerticalSpacing());
		Box showData2 = showData2(contribution);
		panel.add(showData2);
		
		panel.add(createVerticalSpacing());
		Box connections = connections(contribution);
		panel.add(connections);
	/*	
		panel.add(createVerticalSpacing());
		Box runselect = runselect(contribution);
		panel.add(runselect);
	*/	
		//panel.add(createLabelInputField("Move to Position(in): ", positiveDouble, new MouseAdapter() {
			
		//	@Override
		//	public void mousePressed(MouseEvent e) {
		//		KeyboardNumberInput<Double> keyboardInput = contribution.getKeyboardForPositiveNumber();
	//			keyboardInput.show(positiveDouble, contribution.getCallbackForPositiveNumber());
		//	}
	//	}));
		
		//panel.add(createVerticalSpacing());
	//	Box mvBox = positionmv(contribution);
		//panel.add(mvBox);
		
		//panel.add(createVerticalSpacing());
	//	Box spdBox = spdBox(contribution);
		//panel.add(spdBox);
		
		//panel.add(createVerticalSpacing());
		//Box setBox = setBox(contribution);
		//panel.add(setBox);
		
		//panel.add(createVerticalSpacing());
		//Box stBox = startpointBox(contribution);
		//panel.add(stBox);
		
		//panel.add(createVerticalSpacing());
		//Box edBox = endpointBox(contribution);
		//panel.add(edBox);
		
		
		//panel.add(createVerticalSpacing());
	//	Box fwrwBox = fwrwBox(contribution);
		//panel.add(fwrwBox);


		
		//panel.add(createLabelInputField("Current Speed(in/s): ", speedDouble, new MouseAdapter() {
			//@Override
			//public void mousePressed(MouseEvent e) {
				//KeyboardNumberInput<Double> keyboardInput = contribution.getKeyboardForPositiveNumber();
				//keyboardInput.show(speedDouble, contribution.currentspd());
			//}
		//}));
		
		//panel.add(createVerticalSpacing());
		//Box receivedBox = receivedBox(contribution);
		//panel.add(receivedBox);		
		
		panel.add(createVerticalSpacing());
		//JTextArea logTextArea = new JTextArea();
	    JScrollPane logScrollPane = new JScrollPane(logTextArea);
	    logScrollPane.setSize(500, 30);
	    panel.add(logScrollPane,BorderLayout.EAST);


	}
	
	private Box showData1(final NG4CobotinstallationNodeContribution installationNode) {
		
		Box dataBox = Box.createHorizontalBox();
		dataBox.setAlignmentX(Component.LEFT_ALIGNMENT);
	
		
		Dimension a = new Dimension(1000,30);
		dataBox.setMaximumSize(a);
		dataBox.setPreferredSize(a);

		dataBox.add(new JLabel("Act Current[A]: "));
		JTextField ac = installationNode.getActcurrent();
		ac.setEditable(false);
		dataBox.add(ac);
		
		dataBox.add(createHorizontalSpacing());
		dataBox.add(new JLabel("AHC Current SP[A]: "));
		JTextField AHCC = installationNode.getAHCcurrent();
		AHCC.setEditable(false);
		dataBox.add(AHCC);
		
		dataBox.add(createHorizontalSpacing());
		dataBox.add(new JLabel("OSC Excur[S]: "));
		JTextField OSCE = installationNode.getOSCExcur();
		OSCE.setEditable(false);
		dataBox.add(OSCE);	
		
		return dataBox;
	}
	
	private Box showData2(final NG4CobotinstallationNodeContribution installationNode) {	
		
		Box dataBox = Box.createHorizontalBox();
		dataBox.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		
		Dimension a = new Dimension(1000,30);
		dataBox.setMaximumSize(a);
		dataBox.setPreferredSize(a);
		
		
		dataBox.add(new JLabel("OSC Amplit[inch]: "));
		JTextField OSCA = installationNode.getOSCAmplit();
		OSCA.setEditable(false);
		dataBox.add(OSCA);
		
		dataBox.add(createHorizontalSpacing());
		dataBox.add(new JLabel("INDEX Dist[inch]: "));
		JTextField INDD = installationNode.getINDDist();
		INDD.setEditable(false);
		dataBox.add(INDD);
		
		dataBox.add(createHorizontalSpacing());
		dataBox.add(new JLabel("TVL Speed[in/s]: "));
		JTextField TVLS = installationNode.getTVLSpeed();
		TVLS.setEditable(false);
		dataBox.add(TVLS);
		
		
		return dataBox;
		
	}
	
	/*
	private Box runselect (final NG4CobotinstallationNodeContribution installationNode) {
		Box radioBox = Box.createHorizontalBox();
		radioBox.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		JRadioButton optionA = new JRadioButton("Program Enable");
        JRadioButton optionB = new JRadioButton("Program Disable");
        
        // Group the radio buttons
        ButtonGroup group = new ButtonGroup();
        group.add(optionA);
        group.add(optionB);
        
        radioBox.add(optionA);
        radioBox.add(optionB);
        
        optionA.setSelected(true);
        
        optionA.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Code to execute when option1 is selected
            	installationNode.enable();	
                System.out.println("Option A selected");
            }
        });
        
        optionB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Code to execute when option1 is selected
            	installationNode.disable();
                System.out.println("Option B selected");
            }
        });

        return radioBox;

		
	}
	
	*/
	private Box createLabelInputField(String label, final JTextField inputField, MouseAdapter mouseAdapter) {
		Box horizontalBox = Box.createHorizontalBox();
		horizontalBox.setAlignmentX(Component.LEFT_ALIGNMENT);

		JLabel jLabel = new JLabel(label);
		if(inputField != null) {
			inputField.setFocusable(false);
			inputField.setPreferredSize(style.getInputfieldDimension());
			inputField.setMaximumSize(inputField.getPreferredSize());
			inputField.addMouseListener(mouseAdapter);
	
			horizontalBox.add(jLabel);
			horizontalBox.add(inputField);}
		else {
			horizontalBox.add(jLabel);
		}
		
	
		
		return horizontalBox;
	}
	
	

	private Box posspeedBox(final NG4CobotinstallationNodeContribution installationNode) {
	
		Box positionBox = Box.createHorizontalBox();
		positionBox.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		Dimension a = new Dimension(1000,30);
		positionBox.setMaximumSize(a);
		positionBox.setPreferredSize(a);
		positionBox.add(new JLabel("Current Position: "));
		
		JTextField pos = installationNode.getcurretposition();
		//pos.setText(installationNode.getcurretposition().getText());
		pos.setEditable(false);
		//pos.setHorizontalAlignment(JTextField.LEFT);
		
		positionBox.add(pos);
	
		positionBox.add(createHorizontalSpacing());
		positionBox.add(new JLabel("Current Speed: "));
		
		JTextField spd = installationNode.getcurretspeed();
		spd.setEditable(false);
		//spd.setHorizontalAlignment(JTextField.LEFT);
		
		positionBox.add(spd);
	
		return positionBox;
}
	
	private Box connections(final NG4CobotinstallationNodeContribution installationNode) {
		
		Box connBox = Box.createHorizontalBox();
		connBox.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		JButton jconnect = new JButton("NG4 Connect");
		jconnect.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.startudp();

			}
			
		});
		
		JButton jdisconnect = new JButton("NG4 Disconnect");
		jdisconnect.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.endudp();
			}
		});
		
		
		JButton jreset = new JButton("NG4 Reset");
		jreset.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.reset();
			}
		});
		
		connBox.add(jconnect);
		connBox.add(createHorizontalSpacing());
		connBox.add(jdisconnect);
		connBox.add(createHorizontalSpacing());
		connBox.add(jreset);
		
		
		return connBox;

		
	}
/*	
	private Box positionmv(final NG4CobotinstallationNodeContribution installationNode) {
		
		Box mvBox = createLabelInputField("Move to Position(in): ", posDouble, new MouseAdapter() {
			
			@Override
			public void mousePressed(MouseEvent e) {
				KeyboardNumberInput<Double> keyboardInput = installationNode.getKeyboardForPosition();
				keyboardInput.show(posDouble, installationNode.despos());
			}
		});
		
		JButton positionButton = new JButton("GO");
		positionButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.sMove();
			}
		});
		
		
		mvBox.add(createHorizontalSpacing());
		mvBox.add(positionButton);
		mvBox.add(createHorizontalSpacing());
		
		return mvBox;
		
	}
	
	private Box spdBox(final NG4CobotinstallationNodeContribution installationNode) {
		
		Box spBox = createLabelInputField("Desire Speed(in/s): ", speedDouble, new MouseAdapter() {
			
			@Override
			public void mousePressed(MouseEvent e) {
				KeyboardNumberInput<Double> keyboardInput = installationNode.getKeyboardForPositiveNumber();
				keyboardInput.show(speedDouble, installationNode.currentspd());
			}
		});
		
		return spBox;
	}
	
	private Box setBox(final NG4CobotinstallationNodeContribution installationNode) {
		
		Box startsetBox = Box.createHorizontalBox();
		startsetBox.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		startsetBox.add(new JLabel("Start Position: "));
		
		JButton setstartpointButton = new JButton("Set");
		setstartpointButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.startp();;
			}
		});
		
		startsetBox.add(createHorizontalSpacing());
		startsetBox.add(setstartpointButton);
		startsetBox.add(createHorizontalSpacing());
		
		startsetBox.add(new JLabel("End Position: "));
		
		JButton setendpointButton = new JButton("Set");
		setendpointButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.endp();;
			}
		});
		
		startsetBox.add(createHorizontalSpacing());
		startsetBox.add(setendpointButton);
		startsetBox.add(createHorizontalSpacing());
			
		
		JButton actionButton = new JButton("GO");
		actionButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.actionMove();
			}
		});
		
		startsetBox.add(actionButton);
		startsetBox.add(createHorizontalSpacing());
		
		JButton stopButton = new JButton("Stop");
		stopButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.sstop();
			}
		});

		startsetBox.add(createHorizontalSpacing());
		startsetBox.add(stopButton);


		return startsetBox;
		
		
	}
	
	
	private Box fwrwBox(final NG4CobotinstallationNodeContribution installationNode) {
		
		Box mvBox = createLabelInputField("Jog: ", null, new MouseAdapter() {
		});
		
		
		

		JButton fwButton = new JButton("FW");
		
		fwButton.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.fwON();
		
			}
			@Override
			public void mouseReleased(MouseEvent e) {
				installationNode.sOFF();
				
			}
		});
		
		//fwButton.addActionListener(l){
		//	installationNode.generateScript(writer);
		//};
		
		JButton rwButton = new JButton("RW");
		
		rwButton.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.rwON();
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				installationNode.sOFF();
				
			}
		});
		


		mvBox.add(createHorizontalSpacing());
		mvBox.add(fwButton);
		mvBox.add(createHorizontalSpacing());
		mvBox.add(rwButton);

		//UdpCom sendreceive = new UdpCom();

		//mvBox.add(sendreceive);

		
		return mvBox;
	}
	
*/
	
	private Component createHorizontalSpacing() {
		return Box.createRigidArea(new Dimension(style.getHorizontalSpacing(), 0));
	}
	
	private Component createVerticalSpacing() {
		return Box.createRigidArea(new Dimension(0, style.getVerticalSpacing()));
	}
	
	public void log(String message) {
	    	logTextArea.append(message + "\n");

	        logTextArea.setCaretPosition(logTextArea.getDocument().getLength());
	    }
	


}
