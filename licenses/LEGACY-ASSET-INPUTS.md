# Local compatibility asset inputs

Legacy spawn egg sprites originate from Minecraft by Mojang Studios. The source repository does not contain these game assets. The build reads the two sprites from a locally supplied game resource JAR and applies the original mod's colors through the current item tint API.

Use `-PlegacyMinecraftResourcesJar=<local-resource-jar>` or provide the ignored `.local/legacy-minecraft-resources.jar` input.
