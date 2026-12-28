# Diagramme de classes
```mermaid
classDiagram
  Mesurable <|.. InstallationHydraulique
  DetectableFuite <|.. InstallationHydraulique
  InstallationHydraulique <|-- BassinRetentionPluviale
  InstallationHydraulique <|-- EquipementDistribution
  EquipementDistribution <|-- CompteurQuartier
  EquipementDistribution <|-- FontainePubliqueConnectee
  EquipementDistribution <|-- SystemeIrrigationGoutteAGoutte
```
