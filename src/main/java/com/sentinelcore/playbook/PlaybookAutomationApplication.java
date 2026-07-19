package com.sentinelcore.playbook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the SentinelCore Playbook Automation module.
 *
 * <p>Module 10 of the SentinelCore Enterprise Security Operations Platform.
 * Provides a full SOAR-style playbook engine: create, manage, execute, and audit
 * automated security response playbooks.
 */
@SpringBootApplication
public class PlaybookAutomationApplication {

    public static void main(String[] args) {
        SpringApplication.run(PlaybookAutomationApplication.class, args);
    }
}
