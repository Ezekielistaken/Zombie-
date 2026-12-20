# Zombie Animations (Fabric, Minecraft 1.21.11)

Client-side mod. Every player (you and everyone you see) walks around with zombie arms:

* **Normal** - idle, running, sneaking, swimming, anything: arms held straight out in front at exactly 90 degrees, with a small zombie sway.
* **Hurt** - arms shoot straight up into the sky, hold for a beat, then ease back to the zombie pose. They stay up while dying.

Skin sleeves and armor follow the arms. Real zombies/skeletons and other mobs are untouched.

## Download from GitHub

1. Put this project in a GitHub repo (see "Upload to GitHub" below).
2. **Every push** builds the jar automatically: open the repo's **Actions** tab, click the latest run, and download **zombie-animations-jar** at the bottom.
3. For a proper download page, tag a release and GitHub will attach the jar under **Releases**:

       git tag v1.0.0
       git push origin v1.0.0

## Upload to GitHub

Create an empty repo on github.com (no README), then in this folder:

    git init
    git add .
    git commit -m "Zombie Animations"
    git branch -M main
    git remote add origin https://github.com/YOUR_NAME/zombie-animations.git
    git push -u origin main

(You can also drag the whole folder into the repo with GitHub's **Add file > Upload files**, but include the hidden `.github` folder or the auto-build won't run.)

## Build locally

You need JDK 21.

    ./gradlew build        (Windows: gradlew.bat build)

The mod jar is in `build/libs/zombie-animations-1.0.0.jar` (not the `-sources` one).
Drop it in your `mods` folder with Fabric Loader 0.18+ on Minecraft 1.21.11. No Fabric API needed.

Test in a dev client with `./gradlew runClient`.

## Tweak it

All the numbers are in `src/main/java/com/zombieanimations/mixin/HumanoidModelMixin.java`
(arm angles, sway, spread) and `LivingEntityRendererMixin.java` (how long the hurt reaction lasts).
