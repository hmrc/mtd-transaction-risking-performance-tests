/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.perftests

import uk.gov.hmrc.performance.conf.ServicesConfiguration

object Common extends ServicesConfiguration {
  val baseUrl: String       = baseUrlFor("mtd-transaction-risking")
  lazy val loginUrl: String = baseUrlFor("auth-login-api") + "/government-gateway/session/login"

  private def validate(name: String): Unit = {
    val host = readProperty(s"services.$name.host", "").trim
    require(
      host.nonEmpty && !host.startsWith("SET-"),
      s"Set services.$name.host in ${if (runLocal) "services-local.conf" else "services.conf"}"
    )
  }

  def validateService(): Unit = validate("mtd-transaction-risking")
  def validationLogin(): Unit = validate("auth-login-api")
}
