package com.wsi.NG4Cobot.installation;

import java.io.InputStream;
import java.util.Locale;

//import com.wsi.SeventhaxisInstallationNodeView;
//import com.seho.thermoSpray.impl.V3Style;
//import com.seho.thermoSpray.impl.V5Style;
import com.ur.urcap.api.contribution.InstallationNodeContribution;
import com.ur.urcap.api.contribution.InstallationNodeService;
import com.ur.urcap.api.contribution.ViewAPIProvider;
import com.ur.urcap.api.contribution.installation.ContributionConfiguration;
import com.ur.urcap.api.contribution.installation.CreationContext;
import com.ur.urcap.api.contribution.installation.InstallationAPIProvider;
import com.ur.urcap.api.contribution.installation.swing.SwingInstallationNodeService;
import com.ur.urcap.api.contribution.installation.swing.SwingInstallationNodeView;
import com.ur.urcap.api.domain.SystemAPI;
import com.ur.urcap.api.domain.URCapAPI;
import com.ur.urcap.api.domain.data.DataModel;
//import com.ur.urcap.examples.createfeature.internal.installation.CreateFeatureInstallationNodeContribution;
//import com.wsi.seventhaxis.program.SeventhaxisProgramNodeView;
import com.wsi.NG4Cobot.installation.*;

public class NG4CobotInstallationNodeService implements SwingInstallationNodeService<NG4CobotinstallationNodeContribution, NG4CobotInstallationNodeView >{
	
	@Override
	public void configureContribution(ContributionConfiguration configuration) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public String getTitle(Locale locale) {
		// TODO Auto-generated method stub
		return "NG4 Cobot";
	}

	@Override
	public NG4CobotInstallationNodeView createView(ViewAPIProvider apiProvider) {
		// TODO Auto-generated method stub
		SystemAPI systemAPI = apiProvider.getSystemAPI();
		Style style = systemAPI.getSoftwareVersion().getMajorVersion() >= 5 ? new V5Style() : new V3Style();
		return new NG4CobotInstallationNodeView(style);
	}

	@Override
	public NG4CobotinstallationNodeContribution createInstallationNode(
			InstallationAPIProvider apiProvider,
			NG4CobotInstallationNodeView view, 
			DataModel model, 
			CreationContext context) {
		// TODO Auto-generated method stub
		return new NG4CobotinstallationNodeContribution(apiProvider, view,model);
	}





}
