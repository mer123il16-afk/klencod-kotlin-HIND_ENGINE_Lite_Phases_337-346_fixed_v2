package com.hindengine.editor

fun main() {
    var assertions = 0
    check(AssetSizeLimit.process(Double.NaN).isFinite()) { "164 AssetSizeLimit must reject NaN" }
    check(AssetSizeLimit.process(Double.POSITIVE_INFINITY).isFinite()) { "164 AssetSizeLimit must reject infinity" }
    assertions += 2
    check(AssetNameLength.process(Double.NaN).isFinite()) { "165 AssetNameLength must reject NaN" }
    check(AssetNameLength.process(Double.POSITIVE_INFINITY).isFinite()) { "165 AssetNameLength must reject infinity" }
    assertions += 2
    check(AssetImportProgress.process(Double.NaN).isFinite()) { "166 AssetImportProgress must reject NaN" }
    check(AssetImportProgress.process(Double.POSITIVE_INFINITY).isFinite()) { "166 AssetImportProgress must reject infinity" }
    assertions += 2
    check(AssetRetryBackoff.process(Double.NaN).isFinite()) { "167 AssetRetryBackoff must reject NaN" }
    check(AssetRetryBackoff.process(Double.POSITIVE_INFINITY).isFinite()) { "167 AssetRetryBackoff must reject infinity" }
    assertions += 2
    check(AssetCacheWeight.process(Double.NaN).isFinite()) { "168 AssetCacheWeight must reject NaN" }
    check(AssetCacheWeight.process(Double.POSITIVE_INFINITY).isFinite()) { "168 AssetCacheWeight must reject infinity" }
    assertions += 2
    check(AssetPathDepth.process(Double.NaN).isFinite()) { "169 AssetPathDepth must reject NaN" }
    check(AssetPathDepth.process(Double.POSITIVE_INFINITY).isFinite()) { "169 AssetPathDepth must reject infinity" }
    assertions += 2
    check(AssetVersionMajor.process(Double.NaN).isFinite()) { "170 AssetVersionMajor must reject NaN" }
    check(AssetVersionMajor.process(Double.POSITIVE_INFINITY).isFinite()) { "170 AssetVersionMajor must reject infinity" }
    assertions += 2
    check(AssetHashBucket.process(Double.NaN).isFinite()) { "171 AssetHashBucket must reject NaN" }
    check(AssetHashBucket.process(Double.POSITIVE_INFINITY).isFinite()) { "171 AssetHashBucket must reject infinity" }
    assertions += 2
    check(AssetCompressionRatio.process(Double.NaN).isFinite()) { "172 AssetCompressionRatio must reject NaN" }
    check(AssetCompressionRatio.process(Double.POSITIVE_INFINITY).isFinite()) { "172 AssetCompressionRatio must reject infinity" }
    assertions += 2
    check(AssetPriority.process(Double.NaN).isFinite()) { "173 AssetPriority must reject NaN" }
    check(AssetPriority.process(Double.POSITIVE_INFINITY).isFinite()) { "173 AssetPriority must reject infinity" }
    assertions += 2
    check(MeshVertexCount.process(Double.NaN).isFinite()) { "174 MeshVertexCount must reject NaN" }
    check(MeshVertexCount.process(Double.POSITIVE_INFINITY).isFinite()) { "174 MeshVertexCount must reject infinity" }
    assertions += 2
    check(MeshIndexCount.process(Double.NaN).isFinite()) { "175 MeshIndexCount must reject NaN" }
    check(MeshIndexCount.process(Double.POSITIVE_INFINITY).isFinite()) { "175 MeshIndexCount must reject infinity" }
    assertions += 2
    check(MeshLodThreshold.process(Double.NaN).isFinite()) { "176 MeshLodThreshold must reject NaN" }
    check(MeshLodThreshold.process(Double.POSITIVE_INFINITY).isFinite()) { "176 MeshLodThreshold must reject infinity" }
    assertions += 2
    check(MeshWeldTolerance.process(Double.NaN).isFinite()) { "177 MeshWeldTolerance must reject NaN" }
    check(MeshWeldTolerance.process(Double.POSITIVE_INFINITY).isFinite()) { "177 MeshWeldTolerance must reject infinity" }
    assertions += 2
    check(MeshNormalLength.process(Double.NaN).isFinite()) { "178 MeshNormalLength must reject NaN" }
    check(MeshNormalLength.process(Double.POSITIVE_INFINITY).isFinite()) { "178 MeshNormalLength must reject infinity" }
    assertions += 2
    check(MeshUvRepeat.process(Double.NaN).isFinite()) { "179 MeshUvRepeat must reject NaN" }
    check(MeshUvRepeat.process(Double.POSITIVE_INFINITY).isFinite()) { "179 MeshUvRepeat must reject infinity" }
    assertions += 2
    check(MeshTangentHandedness.process(Double.NaN).isFinite()) { "180 MeshTangentHandedness must reject NaN" }
    check(MeshTangentHandedness.process(Double.POSITIVE_INFINITY).isFinite()) { "180 MeshTangentHandedness must reject infinity" }
    assertions += 2
    check(MeshSkinWeight.process(Double.NaN).isFinite()) { "181 MeshSkinWeight must reject NaN" }
    check(MeshSkinWeight.process(Double.POSITIVE_INFINITY).isFinite()) { "181 MeshSkinWeight must reject infinity" }
    assertions += 2
    check(MeshMorphWeight.process(Double.NaN).isFinite()) { "182 MeshMorphWeight must reject NaN" }
    check(MeshMorphWeight.process(Double.POSITIVE_INFINITY).isFinite()) { "182 MeshMorphWeight must reject infinity" }
    assertions += 2
    check(MeshBoundsPadding.process(Double.NaN).isFinite()) { "183 MeshBoundsPadding must reject NaN" }
    check(MeshBoundsPadding.process(Double.POSITIVE_INFINITY).isFinite()) { "183 MeshBoundsPadding must reject infinity" }
    assertions += 2
    check(MaterialMetallic.process(Double.NaN).isFinite()) { "184 MaterialMetallic must reject NaN" }
    check(MaterialMetallic.process(Double.POSITIVE_INFINITY).isFinite()) { "184 MaterialMetallic must reject infinity" }
    assertions += 2
    check(MaterialRoughness.process(Double.NaN).isFinite()) { "185 MaterialRoughness must reject NaN" }
    check(MaterialRoughness.process(Double.POSITIVE_INFINITY).isFinite()) { "185 MaterialRoughness must reject infinity" }
    assertions += 2
    check(MaterialAlpha.process(Double.NaN).isFinite()) { "186 MaterialAlpha must reject NaN" }
    check(MaterialAlpha.process(Double.POSITIVE_INFINITY).isFinite()) { "186 MaterialAlpha must reject infinity" }
    assertions += 2
    check(MaterialEmissive.process(Double.NaN).isFinite()) { "187 MaterialEmissive must reject NaN" }
    check(MaterialEmissive.process(Double.POSITIVE_INFINITY).isFinite()) { "187 MaterialEmissive must reject infinity" }
    assertions += 2
    check(MaterialAnisotropy.process(Double.NaN).isFinite()) { "188 MaterialAnisotropy must reject NaN" }
    check(MaterialAnisotropy.process(Double.POSITIVE_INFINITY).isFinite()) { "188 MaterialAnisotropy must reject infinity" }
    assertions += 2
    check(MaterialNormalScale.process(Double.NaN).isFinite()) { "189 MaterialNormalScale must reject NaN" }
    check(MaterialNormalScale.process(Double.POSITIVE_INFINITY).isFinite()) { "189 MaterialNormalScale must reject infinity" }
    assertions += 2
    check(MaterialOcclusion.process(Double.NaN).isFinite()) { "190 MaterialOcclusion must reject NaN" }
    check(MaterialOcclusion.process(Double.POSITIVE_INFINITY).isFinite()) { "190 MaterialOcclusion must reject infinity" }
    assertions += 2
    check(MaterialClearcoat.process(Double.NaN).isFinite()) { "191 MaterialClearcoat must reject NaN" }
    check(MaterialClearcoat.process(Double.POSITIVE_INFINITY).isFinite()) { "191 MaterialClearcoat must reject infinity" }
    assertions += 2
    check(MaterialTransmission.process(Double.NaN).isFinite()) { "192 MaterialTransmission must reject NaN" }
    check(MaterialTransmission.process(Double.POSITIVE_INFINITY).isFinite()) { "192 MaterialTransmission must reject infinity" }
    assertions += 2
    check(MaterialIor.process(Double.NaN).isFinite()) { "193 MaterialIor must reject NaN" }
    check(MaterialIor.process(Double.POSITIVE_INFINITY).isFinite()) { "193 MaterialIor must reject infinity" }
    assertions += 2
    check(TextureDimension.process(Double.NaN).isFinite()) { "194 TextureDimension must reject NaN" }
    check(TextureDimension.process(Double.POSITIVE_INFINITY).isFinite()) { "194 TextureDimension must reject infinity" }
    assertions += 2
    check(TextureChannelCount.process(Double.NaN).isFinite()) { "195 TextureChannelCount must reject NaN" }
    check(TextureChannelCount.process(Double.POSITIVE_INFINITY).isFinite()) { "195 TextureChannelCount must reject infinity" }
    assertions += 2
    check(TextureAnisotropy.process(Double.NaN).isFinite()) { "196 TextureAnisotropy must reject NaN" }
    check(TextureAnisotropy.process(Double.POSITIVE_INFINITY).isFinite()) { "196 TextureAnisotropy must reject infinity" }
    assertions += 2
    check(TextureMipCount.process(Double.NaN).isFinite()) { "197 TextureMipCount must reject NaN" }
    check(TextureMipCount.process(Double.POSITIVE_INFINITY).isFinite()) { "197 TextureMipCount must reject infinity" }
    assertions += 2
    check(TextureMemoryMb.process(Double.NaN).isFinite()) { "198 TextureMemoryMb must reject NaN" }
    check(TextureMemoryMb.process(Double.POSITIVE_INFINITY).isFinite()) { "198 TextureMemoryMb must reject infinity" }
    assertions += 2
    check(TextureUvOffset.process(Double.NaN).isFinite()) { "199 TextureUvOffset must reject NaN" }
    check(TextureUvOffset.process(Double.POSITIVE_INFINITY).isFinite()) { "199 TextureUvOffset must reject infinity" }
    assertions += 2
    check(TextureWrapRepeat.process(Double.NaN).isFinite()) { "200 TextureWrapRepeat must reject NaN" }
    check(TextureWrapRepeat.process(Double.POSITIVE_INFINITY).isFinite()) { "200 TextureWrapRepeat must reject infinity" }
    assertions += 2
    check(TextureWrapClamp.process(Double.NaN).isFinite()) { "201 TextureWrapClamp must reject NaN" }
    check(TextureWrapClamp.process(Double.POSITIVE_INFINITY).isFinite()) { "201 TextureWrapClamp must reject infinity" }
    assertions += 2
    check(TextureGammaToLinear.process(Double.NaN).isFinite()) { "202 TextureGammaToLinear must reject NaN" }
    check(TextureGammaToLinear.process(Double.POSITIVE_INFINITY).isFinite()) { "202 TextureGammaToLinear must reject infinity" }
    assertions += 2
    check(TextureLinearToGamma.process(Double.NaN).isFinite()) { "203 TextureLinearToGamma must reject NaN" }
    check(TextureLinearToGamma.process(Double.POSITIVE_INFINITY).isFinite()) { "203 TextureLinearToGamma must reject infinity" }
    assertions += 2
    check(CameraFov.process(Double.NaN).isFinite()) { "204 CameraFov must reject NaN" }
    check(CameraFov.process(Double.POSITIVE_INFINITY).isFinite()) { "204 CameraFov must reject infinity" }
    assertions += 2
    check(CameraNearPlane.process(Double.NaN).isFinite()) { "205 CameraNearPlane must reject NaN" }
    check(CameraNearPlane.process(Double.POSITIVE_INFINITY).isFinite()) { "205 CameraNearPlane must reject infinity" }
    assertions += 2
    check(CameraFarPlane.process(Double.NaN).isFinite()) { "206 CameraFarPlane must reject NaN" }
    check(CameraFarPlane.process(Double.POSITIVE_INFINITY).isFinite()) { "206 CameraFarPlane must reject infinity" }
    assertions += 2
    check(CameraAspectRatio.process(Double.NaN).isFinite()) { "207 CameraAspectRatio must reject NaN" }
    check(CameraAspectRatio.process(Double.POSITIVE_INFINITY).isFinite()) { "207 CameraAspectRatio must reject infinity" }
    assertions += 2
    check(CameraPitch.process(Double.NaN).isFinite()) { "208 CameraPitch must reject NaN" }
    check(CameraPitch.process(Double.POSITIVE_INFINITY).isFinite()) { "208 CameraPitch must reject infinity" }
    assertions += 2
    check(CameraYaw.process(Double.NaN).isFinite()) { "209 CameraYaw must reject NaN" }
    check(CameraYaw.process(Double.POSITIVE_INFINITY).isFinite()) { "209 CameraYaw must reject infinity" }
    assertions += 2
    check(CameraZoom.process(Double.NaN).isFinite()) { "210 CameraZoom must reject NaN" }
    check(CameraZoom.process(Double.POSITIVE_INFINITY).isFinite()) { "210 CameraZoom must reject infinity" }
    assertions += 2
    check(CameraDamping.process(Double.NaN).isFinite()) { "211 CameraDamping must reject NaN" }
    check(CameraDamping.process(Double.POSITIVE_INFINITY).isFinite()) { "211 CameraDamping must reject infinity" }
    assertions += 2
    check(CameraOrthoSize.process(Double.NaN).isFinite()) { "212 CameraOrthoSize must reject NaN" }
    check(CameraOrthoSize.process(Double.POSITIVE_INFINITY).isFinite()) { "212 CameraOrthoSize must reject infinity" }
    assertions += 2
    check(CameraExposure.process(Double.NaN).isFinite()) { "213 CameraExposure must reject NaN" }
    check(CameraExposure.process(Double.POSITIVE_INFINITY).isFinite()) { "213 CameraExposure must reject infinity" }
    assertions += 2
    check(SceneObjectCount.process(Double.NaN).isFinite()) { "214 SceneObjectCount must reject NaN" }
    check(SceneObjectCount.process(Double.POSITIVE_INFINITY).isFinite()) { "214 SceneObjectCount must reject infinity" }
    assertions += 2
    check(SceneDepth.process(Double.NaN).isFinite()) { "215 SceneDepth must reject NaN" }
    check(SceneDepth.process(Double.POSITIVE_INFINITY).isFinite()) { "215 SceneDepth must reject infinity" }
    assertions += 2
    check(SceneScaleSafe.process(Double.NaN).isFinite()) { "216 SceneScaleSafe must reject NaN" }
    check(SceneScaleSafe.process(Double.POSITIVE_INFINITY).isFinite()) { "216 SceneScaleSafe must reject infinity" }
    assertions += 2
    check(SceneTimeStamp.process(Double.NaN).isFinite()) { "217 SceneTimeStamp must reject NaN" }
    check(SceneTimeStamp.process(Double.POSITIVE_INFINITY).isFinite()) { "217 SceneTimeStamp must reject infinity" }
    assertions += 2
    check(SceneBlendWeight.process(Double.NaN).isFinite()) { "218 SceneBlendWeight must reject NaN" }
    check(SceneBlendWeight.process(Double.POSITIVE_INFINITY).isFinite()) { "218 SceneBlendWeight must reject infinity" }
    assertions += 2
    check(SceneCellIndex.process(Double.NaN).isFinite()) { "219 SceneCellIndex must reject NaN" }
    check(SceneCellIndex.process(Double.POSITIVE_INFINITY).isFinite()) { "219 SceneCellIndex must reject infinity" }
    assertions += 2
    check(SceneGridSnap.process(Double.NaN).isFinite()) { "220 SceneGridSnap must reject NaN" }
    check(SceneGridSnap.process(Double.POSITIVE_INFINITY).isFinite()) { "220 SceneGridSnap must reject infinity" }
    assertions += 2
    check(SceneSortOrder.process(Double.NaN).isFinite()) { "221 SceneSortOrder must reject NaN" }
    check(SceneSortOrder.process(Double.POSITIVE_INFINITY).isFinite()) { "221 SceneSortOrder must reject infinity" }
    assertions += 2
    check(SceneVisibility.process(Double.NaN).isFinite()) { "222 SceneVisibility must reject NaN" }
    check(SceneVisibility.process(Double.POSITIVE_INFINITY).isFinite()) { "222 SceneVisibility must reject infinity" }
    assertions += 2
    check(SceneLocalOpacity.process(Double.NaN).isFinite()) { "223 SceneLocalOpacity must reject NaN" }
    check(SceneLocalOpacity.process(Double.POSITIVE_INFINITY).isFinite()) { "223 SceneLocalOpacity must reject infinity" }
    assertions += 2
    check(InputAxis.process(Double.NaN).isFinite()) { "224 InputAxis must reject NaN" }
    check(InputAxis.process(Double.POSITIVE_INFINITY).isFinite()) { "224 InputAxis must reject infinity" }
    assertions += 2
    check(InputTriggerThreshold.process(Double.NaN).isFinite()) { "225 InputTriggerThreshold must reject NaN" }
    check(InputTriggerThreshold.process(Double.POSITIVE_INFINITY).isFinite()) { "225 InputTriggerThreshold must reject infinity" }
    assertions += 2
    check(InputDeadzoneShape.process(Double.NaN).isFinite()) { "226 InputDeadzoneShape must reject NaN" }
    check(InputDeadzoneShape.process(Double.POSITIVE_INFINITY).isFinite()) { "226 InputDeadzoneShape must reject infinity" }
    assertions += 2
    check(InputSensitivity.process(Double.NaN).isFinite()) { "227 InputSensitivity must reject NaN" }
    check(InputSensitivity.process(Double.POSITIVE_INFINITY).isFinite()) { "227 InputSensitivity must reject infinity" }
    assertions += 2
    check(InputRepeatRate.process(Double.NaN).isFinite()) { "228 InputRepeatRate must reject NaN" }
    check(InputRepeatRate.process(Double.POSITIVE_INFINITY).isFinite()) { "228 InputRepeatRate must reject infinity" }
    assertions += 2
    check(InputTouchPressure.process(Double.NaN).isFinite()) { "229 InputTouchPressure must reject NaN" }
    check(InputTouchPressure.process(Double.POSITIVE_INFINITY).isFinite()) { "229 InputTouchPressure must reject infinity" }
    assertions += 2
    check(InputPointerDelta.process(Double.NaN).isFinite()) { "230 InputPointerDelta must reject NaN" }
    check(InputPointerDelta.process(Double.POSITIVE_INFINITY).isFinite()) { "230 InputPointerDelta must reject infinity" }
    assertions += 2
    check(InputWheelDelta.process(Double.NaN).isFinite()) { "231 InputWheelDelta must reject NaN" }
    check(InputWheelDelta.process(Double.POSITIVE_INFINITY).isFinite()) { "231 InputWheelDelta must reject infinity" }
    assertions += 2
    check(InputHapticStrength.process(Double.NaN).isFinite()) { "232 InputHapticStrength must reject NaN" }
    check(InputHapticStrength.process(Double.POSITIVE_INFINITY).isFinite()) { "232 InputHapticStrength must reject infinity" }
    assertions += 2
    check(InputHoldSeconds.process(Double.NaN).isFinite()) { "233 InputHoldSeconds must reject NaN" }
    check(InputHoldSeconds.process(Double.POSITIVE_INFINITY).isFinite()) { "233 InputHoldSeconds must reject infinity" }
    assertions += 2
    check(PhysicsMass.process(Double.NaN).isFinite()) { "234 PhysicsMass must reject NaN" }
    check(PhysicsMass.process(Double.POSITIVE_INFINITY).isFinite()) { "234 PhysicsMass must reject infinity" }
    assertions += 2
    check(PhysicsFriction.process(Double.NaN).isFinite()) { "235 PhysicsFriction must reject NaN" }
    check(PhysicsFriction.process(Double.POSITIVE_INFINITY).isFinite()) { "235 PhysicsFriction must reject infinity" }
    assertions += 2
    check(PhysicsRestitution.process(Double.NaN).isFinite()) { "236 PhysicsRestitution must reject NaN" }
    check(PhysicsRestitution.process(Double.POSITIVE_INFINITY).isFinite()) { "236 PhysicsRestitution must reject infinity" }
    assertions += 2
    check(PhysicsGravityScale.process(Double.NaN).isFinite()) { "237 PhysicsGravityScale must reject NaN" }
    check(PhysicsGravityScale.process(Double.POSITIVE_INFINITY).isFinite()) { "237 PhysicsGravityScale must reject infinity" }
    assertions += 2
    check(PhysicsDrag.process(Double.NaN).isFinite()) { "238 PhysicsDrag must reject NaN" }
    check(PhysicsDrag.process(Double.POSITIVE_INFINITY).isFinite()) { "238 PhysicsDrag must reject infinity" }
    assertions += 2
    check(PhysicsVelocityLimit.process(Double.NaN).isFinite()) { "239 PhysicsVelocityLimit must reject NaN" }
    check(PhysicsVelocityLimit.process(Double.POSITIVE_INFINITY).isFinite()) { "239 PhysicsVelocityLimit must reject infinity" }
    assertions += 2
    check(PhysicsAngularLimit.process(Double.NaN).isFinite()) { "240 PhysicsAngularLimit must reject NaN" }
    check(PhysicsAngularLimit.process(Double.POSITIVE_INFINITY).isFinite()) { "240 PhysicsAngularLimit must reject infinity" }
    assertions += 2
    check(PhysicsPenetrationSlop.process(Double.NaN).isFinite()) { "241 PhysicsPenetrationSlop must reject NaN" }
    check(PhysicsPenetrationSlop.process(Double.POSITIVE_INFINITY).isFinite()) { "241 PhysicsPenetrationSlop must reject infinity" }
    assertions += 2
    check(PhysicsSleepThreshold.process(Double.NaN).isFinite()) { "242 PhysicsSleepThreshold must reject NaN" }
    check(PhysicsSleepThreshold.process(Double.POSITIVE_INFINITY).isFinite()) { "242 PhysicsSleepThreshold must reject infinity" }
    assertions += 2
    check(PhysicsFixedDelta.process(Double.NaN).isFinite()) { "243 PhysicsFixedDelta must reject NaN" }
    check(PhysicsFixedDelta.process(Double.POSITIVE_INFINITY).isFinite()) { "243 PhysicsFixedDelta must reject infinity" }
    assertions += 2
    check(AnimationNormalizedTime.process(Double.NaN).isFinite()) { "244 AnimationNormalizedTime must reject NaN" }
    check(AnimationNormalizedTime.process(Double.POSITIVE_INFINITY).isFinite()) { "244 AnimationNormalizedTime must reject infinity" }
    assertions += 2
    check(AnimationSpeed.process(Double.NaN).isFinite()) { "245 AnimationSpeed must reject NaN" }
    check(AnimationSpeed.process(Double.POSITIVE_INFINITY).isFinite()) { "245 AnimationSpeed must reject infinity" }
    assertions += 2
    check(AnimationBlend.process(Double.NaN).isFinite()) { "246 AnimationBlend must reject NaN" }
    check(AnimationBlend.process(Double.POSITIVE_INFINITY).isFinite()) { "246 AnimationBlend must reject infinity" }
    assertions += 2
    check(AnimationFrameRate.process(Double.NaN).isFinite()) { "247 AnimationFrameRate must reject NaN" }
    check(AnimationFrameRate.process(Double.POSITIVE_INFINITY).isFinite()) { "247 AnimationFrameRate must reject infinity" }
    assertions += 2
    check(AnimationDuration.process(Double.NaN).isFinite()) { "248 AnimationDuration must reject NaN" }
    check(AnimationDuration.process(Double.POSITIVE_INFINITY).isFinite()) { "248 AnimationDuration must reject infinity" }
    assertions += 2
    check(AnimationWeight.process(Double.NaN).isFinite()) { "249 AnimationWeight must reject NaN" }
    check(AnimationWeight.process(Double.POSITIVE_INFINITY).isFinite()) { "249 AnimationWeight must reject infinity" }
    assertions += 2
    check(AnimationRootMotion.process(Double.NaN).isFinite()) { "250 AnimationRootMotion must reject NaN" }
    check(AnimationRootMotion.process(Double.POSITIVE_INFINITY).isFinite()) { "250 AnimationRootMotion must reject infinity" }
    assertions += 2
    check(AnimationTransitionSeconds.process(Double.NaN).isFinite()) { "251 AnimationTransitionSeconds must reject NaN" }
    check(AnimationTransitionSeconds.process(Double.POSITIVE_INFINITY).isFinite()) { "251 AnimationTransitionSeconds must reject infinity" }
    assertions += 2
    check(AnimationAdditiveWeight.process(Double.NaN).isFinite()) { "252 AnimationAdditiveWeight must reject NaN" }
    check(AnimationAdditiveWeight.process(Double.POSITIVE_INFINITY).isFinite()) { "252 AnimationAdditiveWeight must reject infinity" }
    assertions += 2
    check(AnimationEventTime.process(Double.NaN).isFinite()) { "253 AnimationEventTime must reject NaN" }
    check(AnimationEventTime.process(Double.POSITIVE_INFINITY).isFinite()) { "253 AnimationEventTime must reject infinity" }
    assertions += 2
    check(AudioVolume.process(Double.NaN).isFinite()) { "254 AudioVolume must reject NaN" }
    check(AudioVolume.process(Double.POSITIVE_INFINITY).isFinite()) { "254 AudioVolume must reject infinity" }
    assertions += 2
    check(AudioPitch.process(Double.NaN).isFinite()) { "255 AudioPitch must reject NaN" }
    check(AudioPitch.process(Double.POSITIVE_INFINITY).isFinite()) { "255 AudioPitch must reject infinity" }
    assertions += 2
    check(AudioPan.process(Double.NaN).isFinite()) { "256 AudioPan must reject NaN" }
    check(AudioPan.process(Double.POSITIVE_INFINITY).isFinite()) { "256 AudioPan must reject infinity" }
    assertions += 2
    check(AudioDecibels.process(Double.NaN).isFinite()) { "257 AudioDecibels must reject NaN" }
    check(AudioDecibels.process(Double.POSITIVE_INFINITY).isFinite()) { "257 AudioDecibels must reject infinity" }
    assertions += 2
    check(AudioLowpass.process(Double.NaN).isFinite()) { "258 AudioLowpass must reject NaN" }
    check(AudioLowpass.process(Double.POSITIVE_INFINITY).isFinite()) { "258 AudioLowpass must reject infinity" }
    assertions += 2
    check(AudioHighpass.process(Double.NaN).isFinite()) { "259 AudioHighpass must reject NaN" }
    check(AudioHighpass.process(Double.POSITIVE_INFINITY).isFinite()) { "259 AudioHighpass must reject infinity" }
    assertions += 2
    check(AudioDoppler.process(Double.NaN).isFinite()) { "260 AudioDoppler must reject NaN" }
    check(AudioDoppler.process(Double.POSITIVE_INFINITY).isFinite()) { "260 AudioDoppler must reject infinity" }
    assertions += 2
    check(AudioDistance.process(Double.NaN).isFinite()) { "261 AudioDistance must reject NaN" }
    check(AudioDistance.process(Double.POSITIVE_INFINITY).isFinite()) { "261 AudioDistance must reject infinity" }
    assertions += 2
    check(AudioPriority.process(Double.NaN).isFinite()) { "262 AudioPriority must reject NaN" }
    check(AudioPriority.process(Double.POSITIVE_INFINITY).isFinite()) { "262 AudioPriority must reject infinity" }
    assertions += 2
    check(AudioFadeSeconds.process(Double.NaN).isFinite()) { "263 AudioFadeSeconds must reject NaN" }
    check(AudioFadeSeconds.process(Double.POSITIVE_INFINITY).isFinite()) { "263 AudioFadeSeconds must reject infinity" }
    assertions += 2
    check(UiScale.process(Double.NaN).isFinite()) { "264 UiScale must reject NaN" }
    check(UiScale.process(Double.POSITIVE_INFINITY).isFinite()) { "264 UiScale must reject infinity" }
    assertions += 2
    check(UiOpacity.process(Double.NaN).isFinite()) { "265 UiOpacity must reject NaN" }
    check(UiOpacity.process(Double.POSITIVE_INFINITY).isFinite()) { "265 UiOpacity must reject infinity" }
    assertions += 2
    check(UiFontSize.process(Double.NaN).isFinite()) { "266 UiFontSize must reject NaN" }
    check(UiFontSize.process(Double.POSITIVE_INFINITY).isFinite()) { "266 UiFontSize must reject infinity" }
    assertions += 2
    check(UiCornerRadius.process(Double.NaN).isFinite()) { "267 UiCornerRadius must reject NaN" }
    check(UiCornerRadius.process(Double.POSITIVE_INFINITY).isFinite()) { "267 UiCornerRadius must reject infinity" }
    assertions += 2
    check(UiSpacing.process(Double.NaN).isFinite()) { "268 UiSpacing must reject NaN" }
    check(UiSpacing.process(Double.POSITIVE_INFINITY).isFinite()) { "268 UiSpacing must reject infinity" }
    assertions += 2
    check(UiAnchor.process(Double.NaN).isFinite()) { "269 UiAnchor must reject NaN" }
    check(UiAnchor.process(Double.POSITIVE_INFINITY).isFinite()) { "269 UiAnchor must reject infinity" }
    assertions += 2
    check(UiScrollPosition.process(Double.NaN).isFinite()) { "270 UiScrollPosition must reject NaN" }
    check(UiScrollPosition.process(Double.POSITIVE_INFINITY).isFinite()) { "270 UiScrollPosition must reject infinity" }
    assertions += 2
    check(UiScrollVelocity.process(Double.NaN).isFinite()) { "271 UiScrollVelocity must reject NaN" }
    check(UiScrollVelocity.process(Double.POSITIVE_INFINITY).isFinite()) { "271 UiScrollVelocity must reject infinity" }
    assertions += 2
    check(UiProgress.process(Double.NaN).isFinite()) { "272 UiProgress must reject NaN" }
    check(UiProgress.process(Double.POSITIVE_INFINITY).isFinite()) { "272 UiProgress must reject infinity" }
    assertions += 2
    check(UiZIndex.process(Double.NaN).isFinite()) { "273 UiZIndex must reject NaN" }
    check(UiZIndex.process(Double.POSITIVE_INFINITY).isFinite()) { "273 UiZIndex must reject infinity" }
    assertions += 2
    check(NavCellSize.process(Double.NaN).isFinite()) { "274 NavCellSize must reject NaN" }
    check(NavCellSize.process(Double.POSITIVE_INFINITY).isFinite()) { "274 NavCellSize must reject infinity" }
    assertions += 2
    check(NavAgentRadius.process(Double.NaN).isFinite()) { "275 NavAgentRadius must reject NaN" }
    check(NavAgentRadius.process(Double.POSITIVE_INFINITY).isFinite()) { "275 NavAgentRadius must reject infinity" }
    assertions += 2
    check(NavAgentHeight.process(Double.NaN).isFinite()) { "276 NavAgentHeight must reject NaN" }
    check(NavAgentHeight.process(Double.POSITIVE_INFINITY).isFinite()) { "276 NavAgentHeight must reject infinity" }
    assertions += 2
    check(NavMaxSlope.process(Double.NaN).isFinite()) { "277 NavMaxSlope must reject NaN" }
    check(NavMaxSlope.process(Double.POSITIVE_INFINITY).isFinite()) { "277 NavMaxSlope must reject infinity" }
    assertions += 2
    check(NavStepHeight.process(Double.NaN).isFinite()) { "278 NavStepHeight must reject NaN" }
    check(NavStepHeight.process(Double.POSITIVE_INFINITY).isFinite()) { "278 NavStepHeight must reject infinity" }
    assertions += 2
    check(NavPathCost.process(Double.NaN).isFinite()) { "279 NavPathCost must reject NaN" }
    check(NavPathCost.process(Double.POSITIVE_INFINITY).isFinite()) { "279 NavPathCost must reject infinity" }
    assertions += 2
    check(NavHeuristicWeight.process(Double.NaN).isFinite()) { "280 NavHeuristicWeight must reject NaN" }
    check(NavHeuristicWeight.process(Double.POSITIVE_INFINITY).isFinite()) { "280 NavHeuristicWeight must reject infinity" }
    assertions += 2
    check(NavWaypointTolerance.process(Double.NaN).isFinite()) { "281 NavWaypointTolerance must reject NaN" }
    check(NavWaypointTolerance.process(Double.POSITIVE_INFINITY).isFinite()) { "281 NavWaypointTolerance must reject infinity" }
    assertions += 2
    check(NavAvoidanceWeight.process(Double.NaN).isFinite()) { "282 NavAvoidanceWeight must reject NaN" }
    check(NavAvoidanceWeight.process(Double.POSITIVE_INFINITY).isFinite()) { "282 NavAvoidanceWeight must reject infinity" }
    assertions += 2
    check(NavUpdateInterval.process(Double.NaN).isFinite()) { "283 NavUpdateInterval must reject NaN" }
    check(NavUpdateInterval.process(Double.POSITIVE_INFINITY).isFinite()) { "283 NavUpdateInterval must reject infinity" }
    assertions += 2
    check(RuntimeDeltaTime.process(Double.NaN).isFinite()) { "284 RuntimeDeltaTime must reject NaN" }
    check(RuntimeDeltaTime.process(Double.POSITIVE_INFINITY).isFinite()) { "284 RuntimeDeltaTime must reject infinity" }
    assertions += 2
    check(RuntimeTimeScale.process(Double.NaN).isFinite()) { "285 RuntimeTimeScale must reject NaN" }
    check(RuntimeTimeScale.process(Double.POSITIVE_INFINITY).isFinite()) { "285 RuntimeTimeScale must reject infinity" }
    assertions += 2
    check(RuntimeFrameRate.process(Double.NaN).isFinite()) { "286 RuntimeFrameRate must reject NaN" }
    check(RuntimeFrameRate.process(Double.POSITIVE_INFINITY).isFinite()) { "286 RuntimeFrameRate must reject infinity" }
    assertions += 2
    check(RuntimeMemoryBudget.process(Double.NaN).isFinite()) { "287 RuntimeMemoryBudget must reject NaN" }
    check(RuntimeMemoryBudget.process(Double.POSITIVE_INFINITY).isFinite()) { "287 RuntimeMemoryBudget must reject infinity" }
    assertions += 2
    check(RuntimePoolCapacity.process(Double.NaN).isFinite()) { "288 RuntimePoolCapacity must reject NaN" }
    check(RuntimePoolCapacity.process(Double.POSITIVE_INFINITY).isFinite()) { "288 RuntimePoolCapacity must reject infinity" }
    assertions += 2
    check(RuntimeTaskPriority.process(Double.NaN).isFinite()) { "289 RuntimeTaskPriority must reject NaN" }
    check(RuntimeTaskPriority.process(Double.POSITIVE_INFINITY).isFinite()) { "289 RuntimeTaskPriority must reject infinity" }
    assertions += 2
    check(RuntimeEventQueue.process(Double.NaN).isFinite()) { "290 RuntimeEventQueue must reject NaN" }
    check(RuntimeEventQueue.process(Double.POSITIVE_INFINITY).isFinite()) { "290 RuntimeEventQueue must reject infinity" }
    assertions += 2
    check(RuntimeCatchupSteps.process(Double.NaN).isFinite()) { "291 RuntimeCatchupSteps must reject NaN" }
    check(RuntimeCatchupSteps.process(Double.POSITIVE_INFINITY).isFinite()) { "291 RuntimeCatchupSteps must reject infinity" }
    assertions += 2
    check(RuntimeAutosaveSeconds.process(Double.NaN).isFinite()) { "292 RuntimeAutosaveSeconds must reject NaN" }
    check(RuntimeAutosaveSeconds.process(Double.POSITIVE_INFINITY).isFinite()) { "292 RuntimeAutosaveSeconds must reject infinity" }
    assertions += 2
    check(RuntimeLogLevel.process(Double.NaN).isFinite()) { "293 RuntimeLogLevel must reject NaN" }
    check(RuntimeLogLevel.process(Double.POSITIVE_INFINITY).isFinite()) { "293 RuntimeLogLevel must reject infinity" }
    assertions += 2
    check(NetworkPort.process(Double.NaN).isFinite()) { "294 NetworkPort must reject NaN" }
    check(NetworkPort.process(Double.POSITIVE_INFINITY).isFinite()) { "294 NetworkPort must reject infinity" }
    assertions += 2
    check(NetworkPacketBytes.process(Double.NaN).isFinite()) { "295 NetworkPacketBytes must reject NaN" }
    check(NetworkPacketBytes.process(Double.POSITIVE_INFINITY).isFinite()) { "295 NetworkPacketBytes must reject infinity" }
    assertions += 2
    check(NetworkTickRate.process(Double.NaN).isFinite()) { "296 NetworkTickRate must reject NaN" }
    check(NetworkTickRate.process(Double.POSITIVE_INFINITY).isFinite()) { "296 NetworkTickRate must reject infinity" }
    assertions += 2
    check(NetworkInterpolation.process(Double.NaN).isFinite()) { "297 NetworkInterpolation must reject NaN" }
    check(NetworkInterpolation.process(Double.POSITIVE_INFINITY).isFinite()) { "297 NetworkInterpolation must reject infinity" }
    assertions += 2
    check(NetworkExtrapolation.process(Double.NaN).isFinite()) { "298 NetworkExtrapolation must reject NaN" }
    check(NetworkExtrapolation.process(Double.POSITIVE_INFINITY).isFinite()) { "298 NetworkExtrapolation must reject infinity" }
    assertions += 2
    check(NetworkTimeout.process(Double.NaN).isFinite()) { "299 NetworkTimeout must reject NaN" }
    check(NetworkTimeout.process(Double.POSITIVE_INFINITY).isFinite()) { "299 NetworkTimeout must reject infinity" }
    assertions += 2
    check(NetworkRetryCount.process(Double.NaN).isFinite()) { "300 NetworkRetryCount must reject NaN" }
    check(NetworkRetryCount.process(Double.POSITIVE_INFINITY).isFinite()) { "300 NetworkRetryCount must reject infinity" }
    assertions += 2
    check(NetworkBandwidthKbps.process(Double.NaN).isFinite()) { "301 NetworkBandwidthKbps must reject NaN" }
    check(NetworkBandwidthKbps.process(Double.POSITIVE_INFINITY).isFinite()) { "301 NetworkBandwidthKbps must reject infinity" }
    assertions += 2
    check(NetworkJitterBuffer.process(Double.NaN).isFinite()) { "302 NetworkJitterBuffer must reject NaN" }
    check(NetworkJitterBuffer.process(Double.POSITIVE_INFINITY).isFinite()) { "302 NetworkJitterBuffer must reject infinity" }
    assertions += 2
    check(NetworkSnapshotRate.process(Double.NaN).isFinite()) { "303 NetworkSnapshotRate must reject NaN" }
    check(NetworkSnapshotRate.process(Double.POSITIVE_INFINITY).isFinite()) { "303 NetworkSnapshotRate must reject infinity" }
    assertions += 2
    check(BuildMinSdk.process(Double.NaN).isFinite()) { "304 BuildMinSdk must reject NaN" }
    check(BuildMinSdk.process(Double.POSITIVE_INFINITY).isFinite()) { "304 BuildMinSdk must reject infinity" }
    assertions += 2
    check(BuildTargetSdk.process(Double.NaN).isFinite()) { "305 BuildTargetSdk must reject NaN" }
    check(BuildTargetSdk.process(Double.POSITIVE_INFINITY).isFinite()) { "305 BuildTargetSdk must reject infinity" }
    assertions += 2
    check(BuildThreads.process(Double.NaN).isFinite()) { "306 BuildThreads must reject NaN" }
    check(BuildThreads.process(Double.POSITIVE_INFINITY).isFinite()) { "306 BuildThreads must reject infinity" }
    assertions += 2
    check(BuildCompression.process(Double.NaN).isFinite()) { "307 BuildCompression must reject NaN" }
    check(BuildCompression.process(Double.POSITIVE_INFINITY).isFinite()) { "307 BuildCompression must reject infinity" }
    assertions += 2
    check(BuildAssetChunk.process(Double.NaN).isFinite()) { "308 BuildAssetChunk must reject NaN" }
    check(BuildAssetChunk.process(Double.POSITIVE_INFINITY).isFinite()) { "308 BuildAssetChunk must reject infinity" }
    assertions += 2
    check(BuildVersionCode.process(Double.NaN).isFinite()) { "309 BuildVersionCode must reject NaN" }
    check(BuildVersionCode.process(Double.POSITIVE_INFINITY).isFinite()) { "309 BuildVersionCode must reject infinity" }
    assertions += 2
    check(BuildTimeout.process(Double.NaN).isFinite()) { "310 BuildTimeout must reject NaN" }
    check(BuildTimeout.process(Double.POSITIVE_INFINITY).isFinite()) { "310 BuildTimeout must reject infinity" }
    assertions += 2
    check(BuildRetry.process(Double.NaN).isFinite()) { "311 BuildRetry must reject NaN" }
    check(BuildRetry.process(Double.POSITIVE_INFINITY).isFinite()) { "311 BuildRetry must reject infinity" }
    assertions += 2
    check(BuildMemoryMb.process(Double.NaN).isFinite()) { "312 BuildMemoryMb must reject NaN" }
    check(BuildMemoryMb.process(Double.POSITIVE_INFINITY).isFinite()) { "312 BuildMemoryMb must reject infinity" }
    assertions += 2
    check(BuildParallelJobs.process(Double.NaN).isFinite()) { "313 BuildParallelJobs must reject NaN" }
    check(BuildParallelJobs.process(Double.POSITIVE_INFINITY).isFinite()) { "313 BuildParallelJobs must reject infinity" }
    assertions += 2
    println("PASS: 150 phase modules, $assertions safety assertions (NaN/Infinity)")
}
