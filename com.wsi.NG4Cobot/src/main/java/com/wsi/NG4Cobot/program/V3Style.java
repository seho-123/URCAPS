package com.wsi.NG4Cobot.program;

import java.awt.Dimension;

import com.wsi.NG4Cobot.program.Style;

public class V3Style extends Style {
	private static final Dimension INPUTFIELD_SIZE = new Dimension(200, 24);

	@Override
	public Dimension getInputfieldDimension() {
		return INPUTFIELD_SIZE;
	}
}
