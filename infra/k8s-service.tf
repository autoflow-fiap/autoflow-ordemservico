resource "kubectl_manifest" "ordemservico_service" {
  yaml_body = file("${path.module}/../k8s/ordemservico-service-internal.yaml")
}
