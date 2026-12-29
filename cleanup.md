# Cleanup

Project: `export/UltraStar-Deluxe__Play/ExportedProject`  Unity 2022.2.4f1

## Scene references moved to the real package scripts
- 346 of 379 scripts matched, 37 files changed
- com.unity.ai.navigation@1.1.1: 59 scripts
- com.unity.inputsystem@1.4.4: 366 scripts
- com.unity.timeline@1.8.0: 376 scripts
- com.unity.vectorgraphics@2.0.0-preview.20: 37 scripts
- com.unity.ugui@3.0.0-exp.4: 304 scripts

iOS settings: product `UltraStar Play`, bundle id `com.duckyisc00l.ultrastarplay`, iOS 15.0

## Removed Unity package scripts
- System.Runtime.CompilerServices.Unsafe (internal)
- Unity.AI.Navigation (14 files)
- Unity.InputSystem (566 files)
- Unity.InternalAPIEngineBridge.003 (internal)
- Unity.Timeline (147 files)
- Unity.VectorGraphics (96 files)
- UnityEngine.UI (196 files)

## Packages added to manifest.json
- com.unity.ai.navigation: 1.1.1  (by date (before 2023-01-27))
- com.unity.inputsystem: 1.4.4  (from the package's own code (UnityEngine/InputSystem/InputSystem.cs))
- com.unity.timeline: 1.8.0  (by date (before 2023-01-27))
- com.unity.vectorgraphics: 2.0.0-preview.20  (by date (before 2023-01-27))
- com.unity.ugui: 1.0.0  (built into the editor)

## Unity-generated classes removed (Unity makes them again)
- Assets/Scripts/com.achimmihca.primeinputactions/UnitySourceGeneratedAssemblyMonoScriptTypes.cs
- Assets/Scripts/Scenes/UnitySourceGeneratedAssemblyMonoScriptTypes.cs
- Assets/Scripts/com.achimmihca.scenechangeanimations/UnitySourceGeneratedAssemblyMonoScriptTypes.cs
- Assets/Scripts/com.achimmihca.protrans/UnitySourceGeneratedAssemblyMonoScriptTypes.cs
- Assets/Scripts/com.achimmihca.uniinject/UnitySourceGeneratedAssemblyMonoScriptTypes.cs
- Assets/Scripts/playshared/UnitySourceGeneratedAssemblyMonoScriptTypes.cs
- Assets/Scripts/Common/UnitySourceGeneratedAssemblyMonoScriptTypes.cs
- Assets/Scripts/IngameDebugConsole.Runtime/UnitySourceGeneratedAssemblyMonoScriptTypes.cs
- Assets/Scripts/Serilog/UnitySourceGeneratedAssemblyMonoScriptTypes.cs
- Assets/Scripts/Plugins/UnitySourceGeneratedAssemblyMonoScriptTypes.cs
- Assets/Scripts/SongEditorScene/UnitySourceGeneratedAssemblyMonoScriptTypes.cs
- Assets/Scripts/com.achimmihca.simplehttpserverforunity/UnitySourceGeneratedAssemblyMonoScriptTypes.cs
- Assets/Scripts/UniRx/UnitySourceGeneratedAssemblyMonoScriptTypes.cs
- Assets/Scripts/com.achimmihca.utfunknownunity/UnitySourceGeneratedAssemblyMonoScriptTypes.cs

## Android-only removed (calls to these must be stubbed)
- AndroidRuntimePermissions.Runtime

## Script folders kept (game code and third-party libraries)
- Common: 241 files
- IngameDebugConsole.Runtime: 36 files
- Plugins: 449 files
- Scenes: 197 files
- Serilog: 215 files
- SongEditorScene: 202 files
- UniRx: 389 files
- com.achimmihca.primeinputactions: 8 files
- com.achimmihca.protrans: 18 files
- com.achimmihca.scenechangeanimations: 6 files
- com.achimmihca.simplehttpserverforunity: 26 files
- com.achimmihca.uniinject: 60 files
- com.achimmihca.utfunknownunity: 352 files
- playshared: 293 files
files after cleanup: 3226, size: 32M
project branch: project-Play-13
