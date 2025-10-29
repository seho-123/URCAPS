package com.wsi.NG4Cobot.impl;

import com.wsi.NG4Cobot.installation.NG4CobotInstallationNodeService;
import com.wsi.NG4Cobot.program.NG4CobotProgramNodeService;
import com.ur.urcap.api.contribution.installation.swing.SwingInstallationNodeService;
import com.ur.urcap.api.contribution.program.swing.SwingProgramNodeService;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;



/**
 * Hello world activator for the OSGi bundle URCAPS contribution
 *
 */
public class Activator implements BundleActivator {
	@Override
	public void start(BundleContext bundleContext) throws Exception {
		
		System.out.println("Seventh Axis and NG4");
		
		bundleContext.registerService(SwingInstallationNodeService.class,  new NG4CobotInstallationNodeService(), null);
		bundleContext.registerService(SwingProgramNodeService.class, new NG4CobotProgramNodeService(), null);
	}

	@Override
	public void stop(BundleContext bundleContext) throws Exception {
		System.out.println("Activator says Goodbye World!");
	}
}

