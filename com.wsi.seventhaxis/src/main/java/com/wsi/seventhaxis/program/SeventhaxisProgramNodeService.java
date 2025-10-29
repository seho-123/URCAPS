package com.wsi.seventhaxis.program;

import java.util.Locale;

import com.ur.urcap.api.contribution.ViewAPIProvider;
import com.ur.urcap.api.contribution.program.ContributionConfiguration;
import com.ur.urcap.api.contribution.program.CreationContext;
import com.ur.urcap.api.contribution.program.ProgramAPIProvider;
import com.ur.urcap.api.contribution.program.swing.SwingProgramNodeService;
import com.ur.urcap.api.domain.data.DataModel;


public class SeventhaxisProgramNodeService implements SwingProgramNodeService<SeventhaxisProgramNodeContribution, SeventhaxisProgramNodeView>{

	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return "SaventhAxisNode";
	}

	@Override
	public void configureContribution(ContributionConfiguration configuration) {
		configuration.setChildrenAllowed(false);
		
	}

	@Override
	public String getTitle(Locale locale) {
		// TODO Auto-generated method stub
		return "Seventh Axis Control";
	}

	@Override
	public SeventhaxisProgramNodeView createView(ViewAPIProvider apiProvider) {
		// TODO Auto-generated method stub
		return new SeventhaxisProgramNodeView(apiProvider);
	}
	

	@Override
	public SeventhaxisProgramNodeContribution createNode(ProgramAPIProvider apiProvider,
			SeventhaxisProgramNodeView view, DataModel model, CreationContext context) {
		// TODO Auto-generated method stub
		return new SeventhaxisProgramNodeContribution(apiProvider, view, model);
	}


}
