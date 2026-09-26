#!/usr/bin/env bash
set -e
SERVER_ADDRESS="${1:-localhost}"
java -cp out org.example.ClientMain "$SERVER_ADDRESS"
