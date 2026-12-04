CREATE DATABASE IF NOT EXISTS TradeComplianceApp;

CREATE TABLE TradeComplianceApp.compliance_rules (
    `compliance_rule_id` INT AUTO_INCREMENT,
    `name` VARCHAR(255),
    `description` VARCHAR(255),
    `rule_type` VARCHAR(255),
    `active` BOOLEAN,
PRIMARY KEY (compliance_rule_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE TradeComplianceApp.compliance_checks (
    `compliance_check_id` INT AUTO_INCREMENT,
    `compliance_rule_id` INT,
    `order_id` INT,
    `portfolio_id` INT,
    `result` VARCHAR(255),
    `checked_at` DATETIME,
PRIMARY KEY (compliance_check_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE TradeComplianceApp.compliance_violations (
    `compliance_violation_id` INT AUTO_INCREMENT,
    `compliance_check_id` INT,
    `severity` VARCHAR(255),
    `description` VARCHAR(255),
    `status` VARCHAR(255),
PRIMARY KEY (compliance_violation_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

CREATE TABLE TradeComplianceApp.restricted_instruments (
    `restricted_instrument_id` INT AUTO_INCREMENT,
    `instrument_id` INT,
    `restriction_type` VARCHAR(255),
    `reason` VARCHAR(255),
    `effective_date` DATETIME,
    `expiration_date` DATETIME,
PRIMARY KEY (restricted_instrument_id)) ENGINE=MyISAM DEFAULT CHARSET=latin1;

USE drcvelocity;
