# HIND ENGINE Lite 12.0.0 — تقرير المراحل 164–313

هذه الدفعة تضيف 150 سياسة/وحدة صغيرة مستقلة قابلة للاستدعاء من Kotlin، موزعة على الأصول والمجسمات والمواد والخامات والكاميرا والمشاهد والإدخال والفيزياء والأنيميشن والصوت وواجهة المستخدم والملاحة والـRuntime والشبكة والبناء. كل وحدة تعالج قيمة رقمية غير منتهية وتعيد قيمة محدودة وآمنة حسب مجال النظام.

## قائمة المراحل

| المرحلة | الوحدة | الوظيفة |
|---:|---|---|
| 164 | AssetSizeLimit | Asset parameter policy with finite-value handling and bounded output |
| 165 | AssetNameLength | Asset parameter policy with finite-value handling and bounded output |
| 166 | AssetImportProgress | Asset parameter policy with finite-value handling and bounded output |
| 167 | AssetRetryBackoff | Asset parameter policy with finite-value handling and bounded output |
| 168 | AssetCacheWeight | Asset parameter policy with finite-value handling and bounded output |
| 169 | AssetPathDepth | Asset parameter policy with finite-value handling and bounded output |
| 170 | AssetVersionMajor | Asset parameter policy with finite-value handling and bounded output |
| 171 | AssetHashBucket | Asset parameter policy with finite-value handling and bounded output |
| 172 | AssetCompressionRatio | Asset parameter policy with finite-value handling and bounded output |
| 173 | AssetPriority | Asset parameter policy with finite-value handling and bounded output |
| 174 | MeshVertexCount | Mesh parameter policy with finite-value handling and bounded output |
| 175 | MeshIndexCount | Mesh parameter policy with finite-value handling and bounded output |
| 176 | MeshLodThreshold | Mesh parameter policy with finite-value handling and bounded output |
| 177 | MeshWeldTolerance | Mesh parameter policy with finite-value handling and bounded output |
| 178 | MeshNormalLength | Mesh parameter policy with finite-value handling and bounded output |
| 179 | MeshUvRepeat | Mesh parameter policy with finite-value handling and bounded output |
| 180 | MeshTangentHandedness | Mesh parameter policy with finite-value handling and bounded output |
| 181 | MeshSkinWeight | Mesh parameter policy with finite-value handling and bounded output |
| 182 | MeshMorphWeight | Mesh parameter policy with finite-value handling and bounded output |
| 183 | MeshBoundsPadding | Mesh parameter policy with finite-value handling and bounded output |
| 184 | MaterialMetallic | Material parameter policy with finite-value handling and bounded output |
| 185 | MaterialRoughness | Material parameter policy with finite-value handling and bounded output |
| 186 | MaterialAlpha | Material parameter policy with finite-value handling and bounded output |
| 187 | MaterialEmissive | Material parameter policy with finite-value handling and bounded output |
| 188 | MaterialAnisotropy | Material parameter policy with finite-value handling and bounded output |
| 189 | MaterialNormalScale | Material parameter policy with finite-value handling and bounded output |
| 190 | MaterialOcclusion | Material parameter policy with finite-value handling and bounded output |
| 191 | MaterialClearcoat | Material parameter policy with finite-value handling and bounded output |
| 192 | MaterialTransmission | Material parameter policy with finite-value handling and bounded output |
| 193 | MaterialIor | Material parameter policy with finite-value handling and bounded output |
| 194 | TextureDimension | Texture parameter policy with finite-value handling and bounded output |
| 195 | TextureChannelCount | Texture parameter policy with finite-value handling and bounded output |
| 196 | TextureAnisotropy | Texture parameter policy with finite-value handling and bounded output |
| 197 | TextureMipCount | Texture parameter policy with finite-value handling and bounded output |
| 198 | TextureMemoryMb | Texture parameter policy with finite-value handling and bounded output |
| 199 | TextureUvOffset | Texture parameter policy with finite-value handling and bounded output |
| 200 | TextureWrapRepeat | Texture parameter policy with finite-value handling and bounded output |
| 201 | TextureWrapClamp | Texture parameter policy with finite-value handling and bounded output |
| 202 | TextureGammaToLinear | Texture parameter policy with finite-value handling and bounded output |
| 203 | TextureLinearToGamma | Texture parameter policy with finite-value handling and bounded output |
| 204 | CameraFov | Camera parameter policy with finite-value handling and bounded output |
| 205 | CameraNearPlane | Camera parameter policy with finite-value handling and bounded output |
| 206 | CameraFarPlane | Camera parameter policy with finite-value handling and bounded output |
| 207 | CameraAspectRatio | Camera parameter policy with finite-value handling and bounded output |
| 208 | CameraPitch | Camera parameter policy with finite-value handling and bounded output |
| 209 | CameraYaw | Camera parameter policy with finite-value handling and bounded output |
| 210 | CameraZoom | Camera parameter policy with finite-value handling and bounded output |
| 211 | CameraDamping | Camera parameter policy with finite-value handling and bounded output |
| 212 | CameraOrthoSize | Camera parameter policy with finite-value handling and bounded output |
| 213 | CameraExposure | Camera parameter policy with finite-value handling and bounded output |
| 214 | SceneObjectCount | Scene parameter policy with finite-value handling and bounded output |
| 215 | SceneDepth | Scene parameter policy with finite-value handling and bounded output |
| 216 | SceneScaleSafe | Scene parameter policy with finite-value handling and bounded output |
| 217 | SceneTimeStamp | Scene parameter policy with finite-value handling and bounded output |
| 218 | SceneBlendWeight | Scene parameter policy with finite-value handling and bounded output |
| 219 | SceneCellIndex | Scene parameter policy with finite-value handling and bounded output |
| 220 | SceneGridSnap | Scene parameter policy with finite-value handling and bounded output |
| 221 | SceneSortOrder | Scene parameter policy with finite-value handling and bounded output |
| 222 | SceneVisibility | Scene parameter policy with finite-value handling and bounded output |
| 223 | SceneLocalOpacity | Scene parameter policy with finite-value handling and bounded output |
| 224 | InputAxis | Input parameter policy with finite-value handling and bounded output |
| 225 | InputTriggerThreshold | Input parameter policy with finite-value handling and bounded output |
| 226 | InputDeadzoneShape | Input parameter policy with finite-value handling and bounded output |
| 227 | InputSensitivity | Input parameter policy with finite-value handling and bounded output |
| 228 | InputRepeatRate | Input parameter policy with finite-value handling and bounded output |
| 229 | InputTouchPressure | Input parameter policy with finite-value handling and bounded output |
| 230 | InputPointerDelta | Input parameter policy with finite-value handling and bounded output |
| 231 | InputWheelDelta | Input parameter policy with finite-value handling and bounded output |
| 232 | InputHapticStrength | Input parameter policy with finite-value handling and bounded output |
| 233 | InputHoldSeconds | Input parameter policy with finite-value handling and bounded output |
| 234 | PhysicsMass | Physics parameter policy with finite-value handling and bounded output |
| 235 | PhysicsFriction | Physics parameter policy with finite-value handling and bounded output |
| 236 | PhysicsRestitution | Physics parameter policy with finite-value handling and bounded output |
| 237 | PhysicsGravityScale | Physics parameter policy with finite-value handling and bounded output |
| 238 | PhysicsDrag | Physics parameter policy with finite-value handling and bounded output |
| 239 | PhysicsVelocityLimit | Physics parameter policy with finite-value handling and bounded output |
| 240 | PhysicsAngularLimit | Physics parameter policy with finite-value handling and bounded output |
| 241 | PhysicsPenetrationSlop | Physics parameter policy with finite-value handling and bounded output |
| 242 | PhysicsSleepThreshold | Physics parameter policy with finite-value handling and bounded output |
| 243 | PhysicsFixedDelta | Physics parameter policy with finite-value handling and bounded output |
| 244 | AnimationNormalizedTime | Animation parameter policy with finite-value handling and bounded output |
| 245 | AnimationSpeed | Animation parameter policy with finite-value handling and bounded output |
| 246 | AnimationBlend | Animation parameter policy with finite-value handling and bounded output |
| 247 | AnimationFrameRate | Animation parameter policy with finite-value handling and bounded output |
| 248 | AnimationDuration | Animation parameter policy with finite-value handling and bounded output |
| 249 | AnimationWeight | Animation parameter policy with finite-value handling and bounded output |
| 250 | AnimationRootMotion | Animation parameter policy with finite-value handling and bounded output |
| 251 | AnimationTransitionSeconds | Animation parameter policy with finite-value handling and bounded output |
| 252 | AnimationAdditiveWeight | Animation parameter policy with finite-value handling and bounded output |
| 253 | AnimationEventTime | Animation parameter policy with finite-value handling and bounded output |
| 254 | AudioVolume | Audio parameter policy with finite-value handling and bounded output |
| 255 | AudioPitch | Audio parameter policy with finite-value handling and bounded output |
| 256 | AudioPan | Audio parameter policy with finite-value handling and bounded output |
| 257 | AudioDecibels | Audio parameter policy with finite-value handling and bounded output |
| 258 | AudioLowpass | Audio parameter policy with finite-value handling and bounded output |
| 259 | AudioHighpass | Audio parameter policy with finite-value handling and bounded output |
| 260 | AudioDoppler | Audio parameter policy with finite-value handling and bounded output |
| 261 | AudioDistance | Audio parameter policy with finite-value handling and bounded output |
| 262 | AudioPriority | Audio parameter policy with finite-value handling and bounded output |
| 263 | AudioFadeSeconds | Audio parameter policy with finite-value handling and bounded output |
| 264 | UiScale | UI parameter policy with finite-value handling and bounded output |
| 265 | UiOpacity | UI parameter policy with finite-value handling and bounded output |
| 266 | UiFontSize | UI parameter policy with finite-value handling and bounded output |
| 267 | UiCornerRadius | UI parameter policy with finite-value handling and bounded output |
| 268 | UiSpacing | UI parameter policy with finite-value handling and bounded output |
| 269 | UiAnchor | UI parameter policy with finite-value handling and bounded output |
| 270 | UiScrollPosition | UI parameter policy with finite-value handling and bounded output |
| 271 | UiScrollVelocity | UI parameter policy with finite-value handling and bounded output |
| 272 | UiProgress | UI parameter policy with finite-value handling and bounded output |
| 273 | UiZIndex | UI parameter policy with finite-value handling and bounded output |
| 274 | NavCellSize | Navigation parameter policy with finite-value handling and bounded output |
| 275 | NavAgentRadius | Navigation parameter policy with finite-value handling and bounded output |
| 276 | NavAgentHeight | Navigation parameter policy with finite-value handling and bounded output |
| 277 | NavMaxSlope | Navigation parameter policy with finite-value handling and bounded output |
| 278 | NavStepHeight | Navigation parameter policy with finite-value handling and bounded output |
| 279 | NavPathCost | Navigation parameter policy with finite-value handling and bounded output |
| 280 | NavHeuristicWeight | Navigation parameter policy with finite-value handling and bounded output |
| 281 | NavWaypointTolerance | Navigation parameter policy with finite-value handling and bounded output |
| 282 | NavAvoidanceWeight | Navigation parameter policy with finite-value handling and bounded output |
| 283 | NavUpdateInterval | Navigation parameter policy with finite-value handling and bounded output |
| 284 | RuntimeDeltaTime | Runtime parameter policy with finite-value handling and bounded output |
| 285 | RuntimeTimeScale | Runtime parameter policy with finite-value handling and bounded output |
| 286 | RuntimeFrameRate | Runtime parameter policy with finite-value handling and bounded output |
| 287 | RuntimeMemoryBudget | Runtime parameter policy with finite-value handling and bounded output |
| 288 | RuntimePoolCapacity | Runtime parameter policy with finite-value handling and bounded output |
| 289 | RuntimeTaskPriority | Runtime parameter policy with finite-value handling and bounded output |
| 290 | RuntimeEventQueue | Runtime parameter policy with finite-value handling and bounded output |
| 291 | RuntimeCatchupSteps | Runtime parameter policy with finite-value handling and bounded output |
| 292 | RuntimeAutosaveSeconds | Runtime parameter policy with finite-value handling and bounded output |
| 293 | RuntimeLogLevel | Runtime parameter policy with finite-value handling and bounded output |
| 294 | NetworkPort | Network parameter policy with finite-value handling and bounded output |
| 295 | NetworkPacketBytes | Network parameter policy with finite-value handling and bounded output |
| 296 | NetworkTickRate | Network parameter policy with finite-value handling and bounded output |
| 297 | NetworkInterpolation | Network parameter policy with finite-value handling and bounded output |
| 298 | NetworkExtrapolation | Network parameter policy with finite-value handling and bounded output |
| 299 | NetworkTimeout | Network parameter policy with finite-value handling and bounded output |
| 300 | NetworkRetryCount | Network parameter policy with finite-value handling and bounded output |
| 301 | NetworkBandwidthKbps | Network parameter policy with finite-value handling and bounded output |
| 302 | NetworkJitterBuffer | Network parameter policy with finite-value handling and bounded output |
| 303 | NetworkSnapshotRate | Network parameter policy with finite-value handling and bounded output |
| 304 | BuildMinSdk | Build parameter policy with finite-value handling and bounded output |
| 305 | BuildTargetSdk | Build parameter policy with finite-value handling and bounded output |
| 306 | BuildThreads | Build parameter policy with finite-value handling and bounded output |
| 307 | BuildCompression | Build parameter policy with finite-value handling and bounded output |
| 308 | BuildAssetChunk | Build parameter policy with finite-value handling and bounded output |
| 309 | BuildVersionCode | Build parameter policy with finite-value handling and bounded output |
| 310 | BuildTimeout | Build parameter policy with finite-value handling and bounded output |
| 311 | BuildRetry | Build parameter policy with finite-value handling and bounded output |
| 312 | BuildMemoryMb | Build parameter policy with finite-value handling and bounded output |
| 313 | BuildParallelJobs | Build parameter policy with finite-value handling and bounded output |

## الاختبارات

اختبار هذه الدفعة يتحقق من أن كل وحدة تتعامل مع `NaN` و`Infinity` دون إخراج قيمة غير منتهية (300 assertion). كما يعيد تشغيل اختبارات المراحل السابقة 104–109 و114–163 واختبار مسارات الأصول.

## حدود هذه الدفعة

- هذه 150 سياسة رقمية مستقلة وليست 150 نظاماً كاملاً أو ميزة UI مكتملة.
- لم يتم ربط كل سياسة بواجهة المحرر أو الـRenderer أو Game View.
- لم يتغير GLB renderer في هذه الدفعة، ولا تعني إضافة سياسات المواد والخامات أن PBR أو تحميل textures أصبح يعمل.
- لا يوجد تصدير APK مستقل للعبة ضمن هذه الدفعة.
- يلزم بناء Android وتجربة فعلية على الجهاز قبل اعتبار أي تغيير في واجهة التطبيق أو OpenGL متحققاً.

## التشغيل

```bash
bash scripts_run_core_tests.sh
```
