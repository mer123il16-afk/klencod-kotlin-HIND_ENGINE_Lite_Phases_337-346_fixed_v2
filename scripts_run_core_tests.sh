#!/usr/bin/env bash
set -euo pipefail
ROOT="$(cd "$(dirname "$0")" && pwd)"
SRC="$ROOT/app/src/main/java/com/hindengine/editor"
OUT="${TMPDIR:-/tmp}/hind-engine-core-tests.jar"
kotlinc \
  "$SRC/EngineModuleRegistry.kt" \
  "$SRC/FixedStepClock.kt" \
  "$SRC/ResourceCache.kt" \
  "$SRC/ProjectAudit.kt" \
  "$SRC/SceneIntegrityAudit.kt" \
  "$SRC/EngineCommandHistory.kt" \
  "$ROOT/tests/Phase104To109CoreTest.kt" \
  -include-runtime -d "$OUT"
java -jar "$OUT"
kotlinc \
  "$SRC/SceneAssetReference.kt" \
  "$ROOT/tests/SceneAssetReferenceTest.kt" \
  -include-runtime -d "${TMPDIR:-/tmp}/hind-engine-asset-reference-tests.jar"
java -jar "${TMPDIR:-/tmp}/hind-engine-asset-reference-tests.jar"
PHASE_FILES=("$SRC"/1[1-6][0-9]_*.kt)
kotlinc "${PHASE_FILES[@]}" "$ROOT/tests/Phase114To163Test.kt" -include-runtime -d "${TMPDIR:-/tmp}/hind-engine-phase114-163.jar"
java -jar "${TMPDIR:-/tmp}/hind-engine-phase114-163.jar"

PHASE_164_313_FILES=("$SRC"/16[4-9]_*.kt "$SRC"/1[7-9][0-9]_*.kt "$SRC"/2[0-9][0-9]_*.kt "$SRC"/30[0-9]_*.kt "$SRC"/31[0-3]_*.kt)
kotlinc "${PHASE_164_313_FILES[@]}" "$ROOT/tests/Phase164To313Test.kt" -include-runtime -d "${TMPDIR:-/tmp}/hind-engine-phase164-313.jar"
java -jar "${TMPDIR:-/tmp}/hind-engine-phase164-313.jar"
kotlinc "$SRC/314_SceneHierarchyGraph.kt" "$ROOT/tests/Phase314To318Test.kt" -include-runtime -d "${TMPDIR:-/tmp}/hind-engine-phase314-318.jar"
java -jar "${TMPDIR:-/tmp}/hind-engine-phase314-318.jar"
kotlinc "$SRC/45_Math3D.kt" "$SRC/314_SceneHierarchyGraph.kt" "$SRC/319_HierarchyWorldTransforms.kt" "$ROOT/tests/Phase319To326Test.kt" -include-runtime -d "${TMPDIR:-/tmp}/hind-engine-phase319-326.jar"
java -jar "${TMPDIR:-/tmp}/hind-engine-phase319-326.jar"

kotlinc "$SRC/45_Math3D.kt" "$SRC/314_SceneHierarchyGraph.kt" "$SRC/319_HierarchyWorldTransforms.kt" "$SRC/327_SceneTransformPipeline.kt" "$ROOT/tests/Phase327To336Test.kt" -include-runtime -d "${TMPDIR:-/tmp}/hind-engine-phase327-336.jar"
java -jar "${TMPDIR:-/tmp}/hind-engine-phase327-336.jar"
