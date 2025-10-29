package com.wsi.NG4Cobot.program;

import java.util.Locale;

import com.ur.urcap.api.contribution.ViewAPIProvider;
import com.ur.urcap.api.contribution.program.ContributionConfiguration;
import com.ur.urcap.api.contribution.program.CreationContext;
import com.ur.urcap.api.contribution.program.ProgramAPIProvider;
import com.ur.urcap.api.contribution.program.swing.SwingProgramNodeService;
import com.ur.urcap.api.domain.SystemAPI;
import com.ur.urcap.api.domain.data.DataModel;
import com.wsi.NG4Cobot.program.NG4CobotProgramNodeView;


public class NG4CobotProgramNodeService implements SwingProgramNodeService<NG4CobotProgramNodeContribution, NG4CobotProgramNodeView>{

	@Override
	public String getId() {
		// TODO Auto-generated method stub
		return "SeventhAxis";
	}

	@Override
	public void configureContribution(ContributionConfiguration configuration) {
		configuration.setChildrenAllowed(false);
		
	}

	@Override
	public String getTitle(Locale locale) {
		// TODO Auto-generated method stub
		return "Seventh Axis";
	}

	@Override
	public NG4CobotProgramNodeView createView(ViewAPIProvider apiProvider) {
		// TODO Auto-generated method stub
		SystemAPI systemAPI = apiProvider.getSystemAPI();
		Style style = systemAPI.getSoftwareVersion().getMajorVersion() >= 5 ? new V5Style() : new V3Style();
		return new NG4CobotProgramNodeView(style);
		//return new SeventhaxisProgramNodeView(apiProvider);
	}
	

	@Override
	public NG4CobotProgramNodeContribution createNode(ProgramAPIProvider apiProvider,
			NG4CobotProgramNodeView view, DataModel model, CreationContext context) {
		// TODO Auto-generated method stub
		return new NG4CobotProgramNodeContribution(apiProvider, view, model);
	}


}
