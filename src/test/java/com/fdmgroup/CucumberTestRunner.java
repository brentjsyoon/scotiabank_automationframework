package com.fdmgroup;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("features")
@ConfigurationParameter(
    key = GLUE_PROPERTY_NAME,
    value = "com.fdmgroup.stepdefinitions"
)
//@ConfigurationParameter(
//	    key = FILTER_TAGS_PROPERTY_NAME,
//	    value = "@Login"
//)
@ConfigurationParameter(
    key = PLUGIN_PROPERTY_NAME,
    value = "pretty, json:target/cucumber-report.json, junit:target/cucumber-report.xml, html:target/cucumber-report.html"
)
public class CucumberTestRunner {
}