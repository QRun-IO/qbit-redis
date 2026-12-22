/*
 * Copyright (c) 2021-2025 Kingsrook, LLC
 * SPDX-License-Identifier: Apache-2.0
 */

/*
 * QQQ - Low-code Application Framework for Engineers.
 * Copyright (C) 2021-2025.  Kingsrook, LLC
 * 651 N Broad St Ste 205 # 6917 | Middletown DE 19709 | United States
 * contact@kingsrook.com
 * https://github.com/Kingsrook/
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */


package com.kingsrook.qbits.redis.api;

import java.nio.charset.StandardCharsets;
import java.util.Objects;

/*******************************************************************************
 ** Immutable trusted application script; never construct from end-user input.
 *******************************************************************************/
public final class RedisScript
{
   private final String source;
   private final String sha;

   /***************************************************************************
    ** Compute the Redis script-cache identifier once, independently of the driver.
    ***************************************************************************/
   public RedisScript(String source)
   {
      this.source = Objects.requireNonNull(source);
      if(source.isBlank())
      {
         throw (new IllegalArgumentException("Redis script must not be blank"));
      }
      this.sha = evalShaId(source.getBytes(StandardCharsets.UTF_8));
   }

   /***************************************************************************
    ** Trusted Lua source used when Redis has evicted its cached script.
    ***************************************************************************/
   public String source()
   {
      return (source);
   }

   /***************************************************************************
    ** Redis protocol SHA-1 identifier, not a security signature.
    ***************************************************************************/
   public String sha()
   {
      return (sha);
   }

   /***************************************************************************
    ** Redis EVALSHA script-cache ID (FIPS 180-4 160-bit digest; protocol ID only).
    ***************************************************************************/
   private static String evalShaId(byte[] input)
   {
      long bitLen = (long) input.length * 8L;
      int paddedLen = ((input.length + 9 + 63) / 64) * 64;
      byte[] msg = new byte[paddedLen];
      System.arraycopy(input, 0, msg, 0, input.length);
      msg[input.length] = (byte) 0x80;
      for(int i = 0; i < 8; i++)
      {
         msg[paddedLen - 1 - i] = (byte) (bitLen >>> (8 * i));
      }
      int h0 = 0x67452301;
      int h1 = 0xEFCDAB89;
      int h2 = 0x98BADCFE;
      int h3 = 0x10325476;
      int h4 = 0xC3D2E1F0;
      int[] w = new int[80];
      for(int offset = 0; offset < paddedLen; offset += 64)
      {
         for(int i = 0; i < 16; i++)
         {
            int j = offset + i * 4;
            w[i] = ((msg[j] & 0xFF) << 24) | ((msg[j + 1] & 0xFF) << 16) | ((msg[j + 2] & 0xFF) << 8) | (msg[j + 3] & 0xFF);
         }
         for(int i = 16; i < 80; i++)
         {
            w[i] = Integer.rotateLeft(w[i - 3] ^ w[i - 8] ^ w[i - 14] ^ w[i - 16], 1);
         }
         int a = h0;
         int b = h1;
         int c = h2;
         int d = h3;
         int e = h4;
         for(int i = 0; i < 80; i++)
         {
            int f;
            int k;
            if(i < 20)
            {
               f = (b & c) | ((~b) & d);
               k = 0x5A827999;
            }
            else if(i < 40)
            {
               f = b ^ c ^ d;
               k = 0x6ED9EBA1;
            }
            else if(i < 60)
            {
               f = (b & c) | (b & d) | (c & d);
               k = 0x8F1BBCDC;
            }
            else
            {
               f = b ^ c ^ d;
               k = 0xCA62C1D6;
            }
            int temp = Integer.rotateLeft(a, 5) + f + e + k + w[i];
            e = d;
            d = c;
            c = Integer.rotateLeft(b, 30);
            b = a;
            a = temp;
         }
         h0 += a;
         h1 += b;
         h2 += c;
         h3 += d;
         h4 += e;
      }
      return (String.format("%08x%08x%08x%08x%08x", h0, h1, h2, h3, h4));
   }
}
