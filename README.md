# Payment Reconciliation Engine

A backend service that reconciles transactions between two sources (e.g. bank statement vs internal order records) — a common requirement in fintech and e-commerce payment systems.

## Problem

Payment reconciliation involves comparing two independent transaction logs to detect missing entries, duplicate entries, and amount mismatches before they cause financial discrepancies at scale.

## Features

- Detects transactions missing from either source

- Flags amount mismatches between matched transactions

- Returns a structured reconciliation report via REST API

## Tech Stack

Java 17, Spring Boot 3, Maven

## Run locally