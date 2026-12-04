#!/usr/bin/env bash
# The upstream release ships the binary JAR with its own POM embedded.
set -euo pipefail
version=1.2.0
base="${MAVEN_REPOSITORY:?Set MAVEN_REPOSITORY to the isolated Maven repository}/com/cognitivedynamics"
lib="$base/fastnoiselitenouveau/$version"
parent="$base/fastnoiselitenouveau-parent/$version"
scratch=$(mktemp -d)
trap 'rm -rf "$scratch"' EXIT
cd "$scratch"
curl -fsSL --retry 3 -o library.jar "https://github.com/ljramones/fastnoiselitenouveau/releases/download/v$version/fastnoiselitenouveau-$version.jar"
curl -fsSL --retry 3 -o parent.pom https://raw.githubusercontent.com/ljramones/fastnoiselitenouveau/9c9fa57c782d6d665142433087d63144f9ba9222/pom.xml
echo '93ba129cda558b9043e371089bfc341019af5ee4ec3c06de81bba8ebf21e2df9  library.jar' | shasum -a 256 -c -
echo 'c3c6e745b00b4b5408721de422f86950c33520cc061cd363eaf5a351cd503218  parent.pom' | shasum -a 256 -c -
unzip -p library.jar META-INF/maven/com.cognitivedynamics/fastnoiselitenouveau/pom.xml > library.pom
mkdir -p "$lib" "$parent"
cp library.jar "$lib/fastnoiselitenouveau-$version.jar"
cp library.pom "$lib/fastnoiselitenouveau-$version.pom"
cp parent.pom "$parent/fastnoiselitenouveau-parent-$version.pom"
