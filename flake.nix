{
  description = "Alfheim is a lighting engine replacement for Minecraft, optimized for performance and fixing many bugs";

  inputs.nixpkgs.url = "https://channels.nixos.org/nixpkgs-unstable/nixexprs.tar.zst";

  outputs = {
    self,
    nixpkgs,
  }: let
    inherit (pkgs) lib;

    system = "x86_64-linux";
    pkgs = import nixpkgs {inherit system;};

    gradleJdk = pkgs.temurin-bin-27;
    gameJdk = pkgs.temurin-bin-8;

    gradle = pkgs.gradle_9.override {
      javaToolchains = [gradleJdk gameJdk];
    };

    runTasks = {
      runClient = "runClient";
      runServer = "runServer";
      runObfuscatedClient = "runObfClient";
      runObfuscatedServer = "runObfServer";
      runVanillaClient = "runVanillaClient";
      runVanillaServer = "runVanillaServer";
    };

    runCommands =
      lib.mapAttrs (
        name: task:
          pkgs.writeShellApplication {
            inherit name;
            runtimeInputs = [gradle pkgs.ov];
            text = ''
              gradle --console=colored ${task} 2>&1 | ov -f -w=f
            '';
          }
      )
      runTasks;
  in {
    devShells.${system}.default = pkgs.mkShellNoCC {
      name = "Alfheim";

      packages =
        [
          gradle

          pkgs.xrandr
        ]
        ++ lib.attrValues runCommands;

      env = {
        GRADLE_OPTS = toString [
          "-Dorg.gradle.java.installations.auto-detect=false"
          "-Dorg.gradle.java.installations.auto-download=false"
        ];

        LD_LIBRARY_PATH = lib.makeLibraryPath (with pkgs; [
          libXcursor
          libXrandr
          libXxf86vm
          libGL
          openal
          libpulseaudio
        ]);
      };
    };
  };
}
