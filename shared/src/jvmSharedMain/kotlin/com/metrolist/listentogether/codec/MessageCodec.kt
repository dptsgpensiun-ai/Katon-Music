/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.metrolist.listentogether.codec

import com.metrolist.shared.listentogether.network.ListenTogetherEnvelope
import com.metrolist.shared.listentogether.network.ListenTogetherMessageCodec
import com.metrolist.shared.listentogether.network.PortableMessageCodec

/**
 * JVM/Android adapter for Listen Together wire messages.
 *
 * Delegates to [PortableMessageCodec] so this source set does not depend on generated
 * protobuf classes when the local `metroproto/` sources are unavailable. The wire format
 * is the same portable protobuf encoding used by other targets.
 */
class MessageCodec(
    override var compressionEnabled: Boolean = false,
) : ListenTogetherMessageCodec {
    private val delegate = PortableMessageCodec(compressionEnabled = compressionEnabled)

    override fun encode(
        msgType: String,
        payload: Any?,
        requestId: Long,
    ): ByteArray {
        delegate.compressionEnabled = compressionEnabled
        return delegate.encode(msgType, payload, requestId)
    }

    override fun decodeEnvelope(data: ByteArray): ListenTogetherEnvelope {
        delegate.compressionEnabled = compressionEnabled
        return delegate.decodeEnvelope(data)
    }

    override fun decodePayload(
        msgType: String,
        payloadBytes: ByteArray,
    ): Any? {
        delegate.compressionEnabled = compressionEnabled
        return delegate.decodePayload(msgType, payloadBytes)
    }
}
