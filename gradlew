#!/usr/bin/env bash
# placeholder gradlew that delegates to system gradle if present
if command -v gradle >/dev/null 2>&1; then
  gradle "$@"
else
  echo "Gradle not found on runner. Please ensure Gradle is available or update CI to install Gradle."
  exit 1
fi
