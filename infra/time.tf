resource "time_sleep" "wait_seconds" {
  depends_on = [
    kubectl_manifest.ordemservico_service
  ]
  create_duration = "120s"
}