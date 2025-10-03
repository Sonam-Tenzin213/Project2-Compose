#!groovy
import jenkins.model.*
import hudson.security.*

def instance = Jenkins.getInstance()

def realm = new HudsonPrivateSecurityRealm(false)
realm.createAccount("admin", System.getenv('JENKINS_ADMIN_PASSWORD') ?: 'ChangeMeAdmin123!')
realm.createAccount("pipeline-user", System.getenv('JENKINS_PIPELINE_PASSWORD') ?: 'ChangeMePipe123!')
instance.setSecurityRealm(realm)

def strategy = new FullControlOnceLoggedInAuthorizationStrategy()
strategy.setAllowAnonymousRead(false)
instance.setAuthorizationStrategy(strategy)

instance.save()
