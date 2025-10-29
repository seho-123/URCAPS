package com.wsi.seventhaxis.program;

import javax.swing.ButtonGroup;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

import com.ur.urcap.api.contribution.ContributionProvider;
import com.ur.urcap.api.contribution.ViewAPIProvider;
import com.ur.urcap.api.contribution.program.swing.SwingProgramNodeService;
import com.ur.urcap.api.contribution.program.swing.SwingProgramNodeView;
import com.wsi.seventhaxis.installation.SeventhaxisInstallationNodeContribution;
import com.wsi.seventhaxis.installation.SeventhaxisInstallationNodeView;

public class SeventhaxisProgramNodeView implements SwingProgramNodeView<SeventhaxisProgramNodeContribution>{

	private final ViewAPIProvider apiProvider;
	private boolean enable;
	private boolean disable;
	
	public SeventhaxisProgramNodeView(ViewAPIProvider apiProvider) {
		this.apiProvider = apiProvider;
	}
	
	@Override
	public void buildUI(JPanel panel, ContributionProvider<SeventhaxisProgramNodeContribution> provider) {
		JRadioButton optionA = new JRadioButton("Enable");
        JRadioButton optionB = new JRadioButton("Disable");
        
   
        // Group the radio buttons
        ButtonGroup group = new ButtonGroup();
        group.add(optionA);
        group.add(optionB);
        
        panel.add(optionA);
        panel.add(optionB);
        
        if(optionA.isSelected()) {
        	//provider.get().enable();
        	
        }
        else if(optionB.isSelected()) {
        	//provider.get().disable();
        	
        }

	}

}
