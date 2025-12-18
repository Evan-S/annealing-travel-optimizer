package openroute

import io.circe.{Decoder, Encoder}
import io.circe.syntax._
import sttp.client4._
import sttp.client4.httpclient.HttpClientFutureBackend
import sttp.client4.circe.asJson
import sttp.model.Uri

import scala.concurrent.{ExecutionContext, Future}

case class OpenRouteServiceClient(apiKey: String)(implicit backend: Backend[Future]) {
  private val baseUrl: Uri = uri"https://api.openrouteservice.org"

  private def authHeader: Map[String, String] =
    Map("Authorization" -> apiKey)

  private def mkUri(endpoint: String): Uri = {
    val ep = endpoint.stripPrefix("/")
    uri"$baseUrl/$ep"
  }

  def get[T: Decoder](endpoint: String, params: Map[String, String] = Map.empty)
                     (implicit ec: ExecutionContext): Future[T] = {
    val fullUri = mkUri(endpoint).addParams(params)

    basicRequest
      .get(fullUri)
      .headers(authHeader)
      .response(asJson[T])
      .send(backend)
      .flatMap { response =>
        response.body match {
          case Right(data) => Future.successful(data)
          case Left(error) => Future.failed(new RuntimeException(s"Request failed: $error"))
        }
      }
  }

  def post[Req: Encoder, Res: Decoder](endpoint: String, body: Req)(implicit ec: ExecutionContext): Future[Res] = {
    val fullUri = mkUri(endpoint)
    val jsonString = body.asJson.noSpaces

    basicRequest
      .post(fullUri)
      .headers(authHeader)
      .contentType("application/json")
      .body(jsonString)
      .response(asJson[Res])
      .send(backend)
      .flatMap { response =>
        response.body match {
          case Right(data) => Future.successful(data)
          case Left(error) => Future.failed(new RuntimeException(s"Request failed: $error"))
        }
      }
  }
}