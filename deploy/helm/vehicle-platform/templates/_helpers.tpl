{{- define "vehicle.fullname" -}}
{{ .Chart.Name }}-{{ .Chart.AppVersion }}
{{- end -}}
{{- define "vehicle.serviceName" -}}
{{ .Values.serviceName | default .Chart.Name }}
{{- end -}}