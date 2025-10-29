package com.wsi.NG4Cobot.program;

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
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import com.ur.urcap.api.contribution.ContributionProvider;
import com.ur.urcap.api.contribution.ViewAPIProvider;
import com.ur.urcap.api.contribution.program.swing.SwingProgramNodeService;
import com.ur.urcap.api.contribution.program.swing.SwingProgramNodeView;
import com.ur.urcap.api.domain.userinteraction.keyboard.KeyboardNumberInput;
import com.wsi.NG4Cobot.program.NG4CobotProgramNodeContribution;
import com.wsi.NG4Cobot.program.NG4CobotProgramNodeView;

public class NG4CobotProgramNodeView implements SwingProgramNodeView<NG4CobotProgramNodeContribution>{

	//private final ViewAPIProvider apiProvider;
	private boolean enable;
	private boolean disable;
	
	private static final int MAXIMUM_FRACTION_DIGITS = 8;
	

	private final Style style;
	private JTextField positiveDouble = new JTextField();
	private JTextField speedDouble = new JTextField();
	private JTextField posDouble = new JTextField();
	private JTextField indexDouble = new JTextField();

	private JTextField startpoint = new JTextField();
	private JTextField endpoint = new JTextField();

	private JTextArea logTextArea = new JTextArea(); 

	private boolean cobot = false;
	
	public NG4CobotProgramNodeView(Style style  ) {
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
	
	public void setindexDouble(Double value) {
		DecimalFormat df = new DecimalFormat("#");
		df.setMaximumFractionDigits(MAXIMUM_FRACTION_DIGITS);
		String indexstringValue = df.format((double) value);
		indexDouble.setText(indexstringValue);
	}
	
	//public void setText(String value) {
	//text.setText(value);
	//}
	
	//public SeventhaxisProgramNodeView(ViewAPIProvider apiProvider) {
	//	this.apiProvider = apiProvider;
	//}
	
	@Override
	public void buildUI(JPanel panel, ContributionProvider<NG4CobotProgramNodeContribution> contribution) {

	
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
		
		positiveDouble.setHorizontalAlignment(JTextField.RIGHT);
		speedDouble.setHorizontalAlignment(JTextField.RIGHT);
		posDouble.setHorizontalAlignment(JTextField.RIGHT);
		indexDouble.setHorizontalAlignment(JTextField.RIGHT);

		//panel.add(createVerticalSpacing());
		//Box selectcontrol = selectcontrol(contribution);
		//panel.add(selectcontrol);
		
		panel.add(createVerticalSpacing());
		Box connections = connections(contribution);
		panel.add(connections);
		
		
		panel.add(createVerticalSpacing());
		Box mvBox = positionmv(contribution);
		panel.add(mvBox);
		
		panel.add(createVerticalSpacing());
		Box spdBox = spdBox(contribution);
		panel.add(spdBox);
		
		panel.add(createVerticalSpacing());
		Box setBox = setBox(contribution);
		panel.add(setBox);
		
		panel.add(createVerticalSpacing());
		Box fwrwBox = fwrwBox(contribution);
		panel.add(fwrwBox);

		panel.add(createVerticalSpacing());
	    Box runselect = runselect(contribution);
	    panel.add(runselect);	
		
		panel.add(createVerticalSpacing());
	    Box optselect = optselect(contribution);
	    panel.add(optselect);
	    
		panel.add(createVerticalSpacing());
		//JTextArea logTextArea = new JTextArea();
	    JScrollPane logScrollPane = new JScrollPane(logTextArea);
	    logScrollPane.setSize(500, 30);
	    panel.add(logScrollPane,BorderLayout.EAST);

}
	
	/*
	private Box selectcontrol (final ContributionProvider<NG4CobotProgramNodeContribution> contribution) {
		Box radioBox = Box.createHorizontalBox();
		
		radioBox.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		radioBox.add(new JLabel("Control Through:  "));
		
		JRadioButton optionA = new JRadioButton("NG4");
        JRadioButton optionB = new JRadioButton("Cobot-standalone");
        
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
            	contribution.get().enNG4control();	
            	cobot=false;
                //System.out.println("Option A selected");
            }
        });
        
        optionB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Code to execute when option1 is selected
            	contribution.get().enCobot();
            	cobot = true;
                //System.out.println("Option B selected");
            }
        });
        
        
        return radioBox;

		
	}
        */
        
	
	private Box runselect (final ContributionProvider<NG4CobotProgramNodeContribution> contribution) {
		Box radioBox = Box.createHorizontalBox();
		
		radioBox.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		radioBox.add(new JLabel("Travel Program Run:  "));
    
		JRadioButton optionC = new JRadioButton("Start move to Left");
        JRadioButton optionD = new JRadioButton("Start move to Right");
        
        // Group the radio buttons
        ButtonGroup group2 = new ButtonGroup();
        group2.add(optionC);
        group2.add(optionD);
        
        
        radioBox.add(optionC);
        radioBox.add(optionD);
        
        optionC.setSelected(true);
        
        
        optionC.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Code to execute when option1 is selected
            	contribution.get().startLeft();	
                //System.out.println("Option A selected");
            }
        });
        
        optionD.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Code to execute when option1 is selected
            	contribution.get().startRight();
                //System.out.println("Option B selected");
            }
        });
        
 
        return radioBox;

		
	}
	
	
	private Box optselect (final ContributionProvider<NG4CobotProgramNodeContribution> contribution) {
		Box radioBox = Box.createHorizontalBox();
		
		radioBox.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		radioBox.add(new JLabel("Travel Path Program :  "));
    
		JRadioButton optionC = new JRadioButton("Single");
        JRadioButton optionD = new JRadioButton("Continue");
        
        // Group the radio buttons
        ButtonGroup group2 = new ButtonGroup();
        group2.add(optionC);
        group2.add(optionD);
        
        
        radioBox.add(optionC);
        radioBox.add(optionD);
        
        optionC.setSelected(true);
        
        
        optionC.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Code to execute when option1 is selected
            	contribution.get().singlePath();	
                //System.out.println("Option A selected");
            }
        });
        
        optionD.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Code to execute when option1 is selected
            	contribution.get().continuePath();
                //System.out.println("Option B selected");
            }
        });
        
 
        return radioBox;

		
	}
	
	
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

	private Box posspeedBox(final ContributionProvider<NG4CobotProgramNodeContribution> contribution) {
	
		Box positionBox = Box.createHorizontalBox();
		positionBox.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		Dimension a = new Dimension(1000,30);
		positionBox.setMaximumSize(a);
		positionBox.setPreferredSize(a);
		positionBox.add(new JLabel("Current Position: "));
		JTextField pos = new JTextField();
	
		JButton jposition = new JButton("Show");
		jposition.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
			pos.setText( contribution.get().getcurretposition() );

			}
			
		});
		//JTextField pos = new JTextField(s);
		//JTextField pos = contribution.get().getcurretposition();
		//pos.setText(installationNode.getcurretposition().getText());
		pos.setEditable(false);
		//pos.setHorizontalAlignment(JTextField.LEFT);
		positionBox.add(jposition);
		positionBox.add(pos);
	
		positionBox.add(createHorizontalSpacing());
		positionBox.add(new JLabel("Current Speed: "));
		
		
		JTextField spd = new JTextField();
		
		JButton jspeed = new JButton("Show");
		jspeed.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
			spd.setText( contribution.get().getcurretspeed());

			}
			
		});
		
		spd.setEditable(false);
		positionBox.add(jspeed);
		positionBox.add(spd);
	
		return positionBox;
}
	
	private Box connections(final ContributionProvider<NG4CobotProgramNodeContribution> contribution) {
		
		Box connBox = Box.createHorizontalBox();
		connBox.setAlignmentX(Component.LEFT_ALIGNMENT);
		connBox.add(new JLabel("Seventh Axis: "));
		
		JButton jconnect = new JButton("Connect");
		jconnect.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				contribution.get().startudp();

			}
			
		});
		
		JButton jdisconnect = new JButton("Disconnect");
		jdisconnect.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				contribution.get().endudp();
			}
		});
		
		
		JButton jreset = new JButton("Reset");
		jreset.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				contribution.get().reset();
			}
		});
		
		
		connBox.add(jconnect);
		connBox.add(createHorizontalSpacing());
		connBox.add(jdisconnect);
		connBox.add(createHorizontalSpacing());
		connBox.add(jreset);

		return connBox;

		
	}
	
	private Box positionmv(final ContributionProvider<NG4CobotProgramNodeContribution> contribution) {
		
		Box mvBox = createLabelInputField("Move Travel(inch): ", posDouble, new MouseAdapter() {
			
			@Override
			public void mousePressed(MouseEvent e) {
				KeyboardNumberInput<Double> keyboardInput = contribution.get().getKeyboardForPosition();
				keyboardInput.show(posDouble, contribution.get().despos());
			}
		});
		
		JButton positionButton = new JButton("GO");
		positionButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				contribution.get().disMove();//sMove(contribution.get().direction);
			}
		});

		
		mvBox.add(createHorizontalSpacing());
		mvBox.add(positionButton);
		mvBox.add(createHorizontalSpacing());

		
		
		JRadioButton optionA = new JRadioButton("LEFT");
        JRadioButton optionB = new JRadioButton("RIGHT");
        
        // Group the radio buttons
        ButtonGroup group = new ButtonGroup();
        group.add(optionA);
        group.add(optionB);
        
        optionA.setSelected(true);
        
        mvBox.add(optionA);
        mvBox.add(optionB);
        
        
        optionA.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Code to execute when option1 is selected
            	contribution.get().goLeft();	
                //System.out.println("Option A selected");
            }
        });
        
        optionB.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Code to execute when option1 is selected
            	contribution.get().goRight();
                //System.out.println("Option B selected");
            }
        });
		
		return mvBox;
		
	}
	

	private Box spdBox(final ContributionProvider<NG4CobotProgramNodeContribution> contribution) {
		
		Box spBox = createLabelInputField("Desire Speed(in/s): ", speedDouble, new MouseAdapter() {
			
			@Override
			public void mousePressed(MouseEvent e) {
				KeyboardNumberInput<Double> keyboardInput = contribution.get().getKeyboardForPositiveNumber();
				keyboardInput.show(speedDouble, contribution.get().currentspd());
			}
		});
		
		return spBox;
	}
	
	private Box setBox(final ContributionProvider<NG4CobotProgramNodeContribution> installationNode) {
		
		Box startsetBox = Box.createHorizontalBox();
		startsetBox.setAlignmentX(Component.LEFT_ALIGNMENT);
		
		startsetBox.add(new JLabel("Start Position: "));
		
		JButton setstartpointButton = new JButton("Set");
		setstartpointButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.get().startp();;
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
				installationNode.get().endp();;
			}
		});
		
		startsetBox.add(createHorizontalSpacing());
		startsetBox.add(setendpointButton);
		startsetBox.add(createHorizontalSpacing());
			
		
		JButton actionButton = new JButton("GO");
		actionButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.get().actionMove();
			}
		});
		
		startsetBox.add(actionButton);
		startsetBox.add(createHorizontalSpacing());
		
		JButton stopButton = new JButton("Stop");
		stopButton.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				installationNode.get().sstop();
			}
		});

		startsetBox.add(createHorizontalSpacing());
		startsetBox.add(stopButton);

		return startsetBox;	
		
	}
	
	
	private Box fwrwBox(final ContributionProvider<NG4CobotProgramNodeContribution> contribution) {
		
		Box mvBox = createLabelInputField("Jog: ", null, new MouseAdapter() {
		});


		JButton fwButton = new JButton("FW");
		
		fwButton.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mousePressed(MouseEvent e) {
				contribution.get().fwON();
		
			}
			@Override
			public void mouseReleased(MouseEvent e) {
				contribution.get().sOFF();
				
			}
		});
	
		JButton rwButton = new JButton("RW");
		
		rwButton.addMouseListener(new MouseAdapter() {
			
			@Override
			public void mousePressed(MouseEvent e) {
				contribution.get().rwON();
			}

			@Override
			public void mouseReleased(MouseEvent e) {
				contribution.get().sOFF();
				
			}
		});
		


		mvBox.add(createHorizontalSpacing());
		mvBox.add(fwButton);
		mvBox.add(createHorizontalSpacing());
		mvBox.add(rwButton);

	
		return mvBox;
	}
	
	
	
	
	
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
	


